package states;

import gui.Button;
import gui.ButtonManager;
import gui.GUI;
import model.Position;
import model.Tower;
import model.map.MapNumber;
import viewer.Color;
import viewer.game.MapViewer;
import viewer.game.TowerViewer;
import viewer.menu.FinalMenuViewer;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class MapState extends StateWithButtons {
    private final MapViewer mapviewer;
    private final TowerViewer towerViewer;
    private List<Tower> towers = new ArrayList<>();
    //private Navigator navigator;

    public MapState(GUI gui, Navigator navigator, MapNumber mapNumber) throws IOException {
        super(gui, navigator);
        //this.navigator = navigator;
        this.towerViewer = new TowerViewer();
        this.mapviewer = new MapViewer(mapNumber, new Position(0, 0));

        //when everything is created/done, initialize buttons
        initButtons();
    }


    @Override
    public void menu() throws IOException {
        gui.clear();
        mapviewer.draw(gui);
        for (Tower tower : towers) {
            towerViewer.draw(gui, tower);
        }

        //desenhar UI
        gui.drawText(new Position(75, 1), "Q quit", Color.RED, Color.BLACK);
        gui.drawText(new Position(75, 3), "1,2,3 change map", Color.RED, Color.BLACK);
        gui.drawText(new Position(75, 5), "P play menu", Color.RED, Color.BLACK);
        gui.drawText(new Position(75, 7), "O options menu", Color.RED, Color.BLACK);
        gui.drawText(new Position(75, 9), "ESC pause game", Color.RED, Color.BLACK);
        gui.drawText(new Position(75, 11), "L GameOver menu", Color.RED, Color.BLACK);
        gui.drawText(new Position(75, 13), "k PreGame menu", Color.RED, Color.BLACK);

        drawButtons();

        gui.refresh();
    }

    private void handleMouseClick(Position position){
        buttonManager.handleMouseClick(position);
    }

    @Override
    public void keyPressed(GUI.ACTION action) {
        //GameManager gameManager = GameManager.get();

        switch (action) {
            case MAP1 -> setMapSafe(MapNumber.MAP1);
            case MAP2 -> setMapSafe(MapNumber.MAP2);
            case MAP3 -> setMapSafe(MapNumber.MAP3);

            //temporary implementation
            case QUIT -> navigator.quit();
            case PLAY -> navigator.startMap(MapNumber.MAP1);
            case PAUSE  -> navigator.changeState(new PauseMenuState(gui, navigator));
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
            Tower newTower = new Tower(position);
            towers.add(newTower);
            System.out.println("Torre colocada em: " + position.getX() + ", " + position.getY());
        } else {
            System.out.println("Posição Inválida");
        }
    }

    private boolean isValidTowerPosition(Position position) {
        //temporary implementation
        return position.getX() >= 0 && position.getX() < 70 &&
                position.getY() >= 0 && position.getY() < 40;
    }

    private void setMapSafe(MapNumber n) {
        try {
            mapviewer.setMap(n);
        } catch (IOException e) {
        }
    }

    @Override
    protected void setupButtons() {
        Button towerBtn = new Button(new Position(79, 15), "TOWER", () -> {
            System.out.println("Modo de colocação: Tower");
        }, Color.BLACK,Color.WHITE);
        buttonManager.addButton(towerBtn);
    }
}
