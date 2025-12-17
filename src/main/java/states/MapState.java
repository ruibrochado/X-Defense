package states;

import gui.Button;
import gui.ButtonManager;
import gui.GUI;
import model.Arena;
import model.Position;
import model.Tower;
import model.WaveManager;
import model.map.MapNumber;
import viewer.Color;
import viewer.game.*;
import viewer.menu.FinalMenuViewer;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class MapState extends StateWithButtons {
    private final MapViewer mapViewer;
    private final TowerViewer towerViewer;
    private List<Tower> towers = new ArrayList<>();
    private final HudViewer hudViewer;
    private final Arena arena;
    private final WaveManager waveManager;
    private final EnemyViewer enemyViewer;

    private int coins = 500;
    private int wave = 1;
    private int baseHp = 100;


    public MapState(GUI gui, Navigator navigator, MapNumber mapNumber) throws IOException {
        super(gui, navigator);
        this.arena = new Arena(70,40);
        this.waveManager = new WaveManager(arena);
        this.enemyViewer = new EnemyViewer();

        this.towerViewer = new TowerViewer();
        this.mapViewer = new MapViewer(mapNumber, new Position(0, 0));
        this.hudViewer = new HudViewer();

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
            this.baseHp -= damage;
            if (this.baseHp <= 0){
                navigator.changeState(new GameOverMenuState(gui,navigator));
            }
        }

        //adicionar moedas
        int earned = arena.getCoinsEarnedThisFrame();
        this.coins += earned;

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
        for (Tower tower : towers) {
            towerViewer.draw(gui, tower);
        }

        for (model.Enemy enemy : arena.getEnemies()) {
            enemyViewer.draw(gui, enemy);
        }

        //desenhar UI
        hudViewer.draw(gui, wave, baseHp, coins);
        drawButtons();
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
            mapViewer.setMap(n);
        } catch (IOException e) {
        }
    }

    @Override
    protected void setupButtons() {
        Button towerBtn = new Button(new Position(78, 15), "TOWER", () -> {
            System.out.println("Modo de colocação: Tower");
        }, Color.BLACK,Color.WHITE);
        buttonManager.addButton(towerBtn);

        //botao para começar a wave
        Button startBtn = new Button(new Position(78, 33), "START", () -> {
            // só deixa se já tiver acabado a wave anterior
            if (!waveManager.isWaveActive()) {
                waveManager.startNextWave();

                // atualiza a variavel local wave
                this.wave = waveManager.getCurrentWaveNumber();
            } else {
                System.out.println("Espere a wave acabar!");
            }
        }, Color.BLACK,Color.WHITE);
        buttonManager.addButton(startBtn);
    }
}
