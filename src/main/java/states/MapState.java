package states;

import gui.Button;
import gui.ButtonManager;
import gui.GUI;
import model.CloseRangeTower;
import model.Enemy;
import model.Position;
import model.Tower;
import model.map.MapNumber;
import viewer.Color;
import viewer.game.HudViewer;
import viewer.game.MapViewer;
import viewer.game.SpriteViewer;
import viewer.game.TowerViewer;
import viewer.menu.FinalMenuViewer;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class MapState extends StateWithButtons {
    private final MapViewer mapViewer;
    private final TowerViewer towerViewer;
    private List<Tower> towers = new ArrayList<>();
    private final HudViewer hudViewer;
    private static final int MAP_WIDTH = 70;
    private static final int MAP_HEIGHT = 40;
    private static final int CLOSE_RANGE_TOWER_RANGE = 2;
    private Tower lastPlacedTower = null;

    private int coins = 500;
    private int wave = 1;
    private int baseHp = 100;


    public MapState(GUI gui, Navigator navigator, MapNumber mapNumber) throws IOException {
        super(gui, navigator);
        this.towerViewer = new TowerViewer();
        this.mapViewer = new MapViewer(mapNumber, new Position(0, 0));
        this.hudViewer = new HudViewer();

        //when everything is created/done, initialize buttons
        initButtons();
    }

    @Override
    protected void drawBackground() throws IOException {
        mapViewer.draw(gui);
        if (lastPlacedTower != null) {
            drawRangeOverlay(gui, lastPlacedTower.getPosition(), CLOSE_RANGE_TOWER_RANGE);
        }

        for (Tower tower : towers) {
            towerViewer.draw(gui, tower);
        }

        //draw UI
        hudViewer.draw(gui, wave, baseHp, coins);
        drawButtons();
    }

    private void drawRangeOverlay(GUI gui, Position center, int range) {
        for (int y = 0; y < MAP_HEIGHT; y++) {
            for (int x = 0; x < MAP_WIDTH; x++) {
                Position p = new Position(x, y);
                if (inRange(center, p, range)) {
                    gui.drawText(p, " ", Color.BLACK, Color.GREY);
                }
            }
        }
    }

    private boolean inRange(Position a, Position b, int range) {
        int dx = Math.abs(a.getX() - b.getX());
        int dy = Math.abs(a.getY() - b.getY());
        return dx + dy <= range;
    }


    private void handleMouseClick(Position position){
        buttonManager.handleMouseClick(position);
    }

    @Override
    public void keyPressed(GUI.ACTION action) {
        switch (action) {
            case MAP1 -> setMapSafe(MapNumber.MAP1);
            case MAP2 -> setMapSafe(MapNumber.MAP2);
            case MAP3 -> setMapSafe(MapNumber.MAP3);

            //temporary implementation
            case QUIT -> navigator.quit();
            case PLAY -> navigator.startMap(MapNumber.MAP1);
            case PAUSE  ->  navigator.pushState(new PauseMenuState(gui, navigator));
            case OPTIONS -> navigator.changeState(new OptionsMenuState(gui, navigator));
            case PREGAME-> navigator.changeState(new PreGameMenuState(gui, navigator));
            case GAMEOVER -> navigator.changeState(new GameOverMenuState(gui, navigator));
            case FINAL -> navigator.changeState(new FinalMenuState(gui, navigator));
            case WON -> navigator.changeState(new LevelWonMenuState(gui, navigator));
        }
        if (buttonManager.hasPlacementPosition()) {
            Position position = buttonManager.getAndClearPlacementPosition();
            placeTower(position);
        }
    }

    private void placeTower(Position position) {
        if (isValidTowerPosition(position)) {
            Tower newTower = new CloseRangeTower(position);
            towers.add(newTower);
            lastPlacedTower = newTower;

            System.out.println("Torre colocada em: " + position.getX() + ", " + position.getY());
        }

        else {
            System.out.println("Posição Inválida");
        }
    }

    private boolean isValidTowerPosition(Position position) {
        if (position.getX() <= 0 || position.getX() >= 70 - 1) return false; // don't allow border
        if (position.getY() <= 0 || position.getY() >= 40 - 1) return false;

        for (Tower t : towers) {
            if (t.getPosition().equals(position)) return false;
        }

        return mapViewer.isBuildable(position);
    }

    private void setMapSafe(MapNumber n) {
        try {
            mapViewer.setMap(n);
        } catch (IOException e) {
        }
    }

    @Override
    protected void setupButtons() {
        //close-range tower button
        Button closerangetowerBtn = new Button(new Position(76, 15), "CLOSE-RANGE", () -> {
            System.out.println("Modo de colocação: Close-range Tower");
        }, Color.BLACK,Color.WHITE);
        buttonManager.addButton(closerangetowerBtn);

        //long-range tower button
        Button longrangetowerBtn = new Button(new Position(76, 17), "LONG-RANGE", () -> {
            System.out.println("Modo de colocação: Long-range Tower");
        }, Color.BLACK,Color.WHITE);
        buttonManager.addButton(longrangetowerBtn);

        //button to start enemy wave
        Button startBtn = new Button(new Position(78, 33), "START", () -> {
            //to be implemented
        }, Color.BLACK,Color.WHITE);
        buttonManager.addButton(startBtn);
    }
}
