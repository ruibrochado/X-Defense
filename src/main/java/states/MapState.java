package states;

import controller.MapController;
import gui.Button;
import gui.GUI;
import model.Arena;
import model.Position;
import model.WaveManager;
import model.game.GameSession;
import model.map.MapModel;
import model.map.MapNumber;
import model.tower.Tower;
import model.tower.TowerFactory;
import model.tower.TowerType;
import viewer.Color;
import viewer.game.*;
import viewer.menu.FinalMenuViewer;
import viewer.game.HudViewer;
import viewer.game.MapViewer;
import viewer.game.RangeOverlayViewer;
import viewer.game.TowerViewer;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class MapState extends StateWithButtons {
    private final MapViewer mapViewer;
    private final TowerViewer towerViewer;
    private final HudViewer hudViewer;
    private final Arena arena;
    private final WaveManager waveManager;
    private final EnemyViewer enemyViewer;

    //private int coins = 500;
    //private int wave = 1;
    //private int baseHp = 100;
    private final GameSession session;
    private final MapController controller;
    private final RangeOverlayViewer rangeOverlayViewer;


    public MapState(GUI gui, Navigator navigator, MapNumber mapNumber) throws IOException {
        super(gui, navigator);
        this.arena = new Arena(70,40);
        this.waveManager = new WaveManager(arena);
        this.enemyViewer = new EnemyViewer();

        MapModel mapModel = new MapModel(mapNumber);
        this.session = new GameSession(mapModel, new TowerFactory());
        this.controller = new MapController(session);
        this.mapViewer = new MapViewer(mapModel, new Position(0, 0));
        this.towerViewer = new TowerViewer();
        this.hudViewer = new HudViewer();
        this.rangeOverlayViewer = new RangeOverlayViewer();

        //when everything is created/done, initialize buttons
        initButtons();
    }

    @Override
    public void step(long time) {
        waveManager.update();

        arena.update(time);

        int damage = arena.getDamageTakenThisFrame();

        //adicionar dano recebido (inimigos chegaram ao fim)
        if (damage > 0) {
            session.applyDamage(damage);
            //this.baseHp -= damage;
            //if (this.baseHp <= 0){
            if (session.isGameOver()) {
                navigator.changeState(new GameOverMenuState(gui,navigator));
                return;
            }
        }

        //adicionar moedas
        int earned = arena.getCoinsEarnedThisFrame();
        //this.coins += earned;
        session.addCoins(earned);

        //se não existirem mais waves e esta tiver acabado -> vitória
        if (!waveManager.isWaveActive()){
            if (!waveManager.hasNextWave()){
                navigator.changeState(new LevelWonMenuState(gui, navigator));
            }
        }
    }

    @Override
    protected void drawBackground() throws IOException {
        mapViewer.draw(gui);

        if (controller.getPlacingType() != null && controller.getPreview() != null) {
            Color overlay = controller.isInvalidBlinkOn() ? Color.RED : Color.GREY;
            rangeOverlayViewer.draw(gui, session.getMap().getWidth(), session.getMap().getHeight(),
                    controller.getPreview(), controller.getPlacingType().getRange(), overlay);

            if (controller.isInvalidFlashActive()) {
                gui.drawChar(controller.getPreview(), 'X', Color.RED);
            }
        }

        List<Tower> towers = session.getTowersSnapshot();
        for (Tower t : towers) {
            towerViewer.draw(gui, t);
        }

        for (model.Enemy enemy : arena.getEnemies()) {
            enemyViewer.draw(gui, enemy);
        }

        //desenhar UI
        //hudViewer.draw(gui, wave, baseHp, session.getCoins());
        drawButtons();
        //tirar pq é repetido
        hudViewer.draw(gui, session.getWave(), session.getBaseHp(), session.getCoins());
    }

    @Override
    public void onMouseClick(Position clickPos) {
        int mapW = session.getMap().getWidth();
        int mapH = session.getMap().getHeight();

        if (clickPos.getX() >= mapW) {
            buttonManager.handleMouseClick(clickPos);
            return;
        }

        if (clickPos.getY() < 0 || clickPos.getY() >= mapH) return;

        controller.onMapClick(new Position(clickPos.getX(), clickPos.getY()));
    }


    @Override
    public void keyPressed(GUI.ACTION action) {
        switch (action) {
            case MAP1 -> setMapSafe(MapNumber.MAP1);
            case MAP2 -> setMapSafe(MapNumber.MAP2);
            case MAP3 -> setMapSafe(MapNumber.MAP3);

            //temporary implementation
            //case QUIT -> navigator.quit();
            case PLAY -> navigator.startMap(MapNumber.MAP1);
            case PAUSE  ->  navigator.pushState(new PauseMenuState(gui, navigator));
            //case OPTIONS -> navigator.changeState(new OptionsMenuState(gui, navigator));
            case PREGAME-> navigator.changeState(new PreGameMenuState(gui, navigator));
            case GAMEOVER -> navigator.changeState(new GameOverMenuState(gui, navigator));
            case FINAL -> navigator.changeState(new FinalMenuState(gui, navigator));
            case WON -> navigator.changeState(new LevelWonMenuState(gui, navigator));
        }
    }

    private void setMapSafe(MapNumber n) {
        try {
            session.getMap().setMap(n);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    protected void setupButtons() {
        //close-range tower button
        Button closerangetowerBtn = new Button(new Position(76, 15), "CLOSE-RANGE", () -> {
            controller.selectTower(TowerType.CLOSE_RANGE);
            System.out.println("Modo de colocação: Close-range Tower (click to preview, click again to place)");
        }, Color.BLACK, Color.WHITE);
        buttonManager.addButton(closerangetowerBtn);

        //long-range tower button
        Button longrangetowerBtn = new Button(new Position(76, 17), "LONG-RANGE", () -> {
            controller.selectTower(TowerType.LONG_RANGE);
            System.out.println("Modo de colocação: Long-range Tower");
        }, Color.BLACK,Color.WHITE);
        buttonManager.addButton(longrangetowerBtn);

        Button aoetowerBtn = new Button(new Position(76, 19), "AOE", () -> {
            controller.selectTower(TowerType.AOE);
            System.out.println("Modo de colocação: AoE Tower");
        }, Color.BLACK,Color.WHITE);
        buttonManager.addButton(aoetowerBtn);


        //botao para começar a wave
        Button startBtn = new Button(new Position(78, 33), "START", () -> {
            // só deixa se já tiver acabado a wave anterior
            if (!waveManager.isWaveActive()) {
                waveManager.startNextWave();
                session.setWave(waveManager.getCurrentWaveNumber());
                // atualiza a variavel local wave
                //this.wave = waveManager.getCurrentWaveNumber();
            } else {
                System.out.println("Espere a wave acabar!");
            }
        }, Color.BLACK,Color.WHITE);
        buttonManager.addButton(startBtn);
    }
}
