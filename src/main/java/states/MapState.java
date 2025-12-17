package states;

import controller.MapController;
import gui.Button;
import gui.GUI;
import model.Arena;
import model.FrameResult;
import model.Position;
import model.enemy.Enemy;
import model.tower.Tower;
import model.GameSession;
import model.map.MapModel;
import model.map.MapNumber;
import model.tower.TowerFactory;
import model.tower.TowerType;
import model.tower.upgrade.UpgradeType;
import viewer.Color;
import viewer.game.*;
import viewer.game.HudViewer;
import viewer.game.MapViewer;
import viewer.game.RangeOverlayViewer;
import viewer.game.TowerViewer;

import java.io.IOException;
import java.util.List;

public class MapState extends StateWithButtons {
    private final MapViewer mapViewer;
    private final TowerViewer towerViewer;
    private final HudViewer hudViewer;
    private final EnemyViewer enemyViewer;

    private final GameSession session;
    private final MapController controller;
    private final RangeOverlayViewer rangeOverlayViewer;

    private Button dmgUpgradeBtn;
    private Button spdUpgradeBtn;
    private Button startBtn;

    public MapState(GUI gui, Navigator navigator, MapNumber mapNumber) throws IOException {
        super(gui, navigator);
        MapModel mapModel = new MapModel(mapNumber);
        this.enemyViewer = new EnemyViewer();
        this.session = new GameSession(mapModel, new TowerFactory(), 75,35);
        this.controller = new MapController(session);
        this.mapViewer = new MapViewer(mapModel, new Position(0, 0));
        this.towerViewer = new TowerViewer();
        this.hudViewer = new HudViewer();
        this.rangeOverlayViewer = new RangeOverlayViewer();

        initButtons();
    }

    @Override
    public void step(long time) {
        GUI.ACTION action = GUI.ACTION.NONE;
        try {
            action = gui.getNextAction();
        } catch (IOException e) {
            // Ignore input errors for this tick
        }

        if (action == GUI.ACTION.PAUSE) {
            navigator.pushState(new PauseMenuState(gui, navigator));
        }

        FrameResult r = session.update(time);

        if (r.baseDestroyed) {
            navigator.changeState(new GameOverMenuState(gui, navigator));
            return;
        }

        if (r.victory) {
            navigator.changeState(new LevelWonMenuState(gui, navigator));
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

        for (Enemy enemy : session.getArena().getEnemiesSnapshot()) {
            enemyViewer.draw(gui, enemy);
        }

        if (controller.getPlacingType() != null) {
            gui.drawText(new Position(76,20), "PRESS  X  TO", Color.WHITE, Color.BLACK);
            gui.drawText(new Position(76,22), "CANCEL TOWER", Color.WHITE, Color.BLACK);
        } else {
            boolean showUpgradeMessage = session.isBetweenWaves() && controller.getSelectedTower() == null;
            if (showUpgradeMessage) {
                gui.drawText(new Position(75, 21), " CLICK IN ANY", Color.WHITE, Color.BLACK);
                gui.drawText(new Position(74, 23), "TOWER TO UPGRADE", Color.WHITE, Color.BLACK);
            }
        }

        String msg = controller.getUiMessage();
        if (msg != null) {
            gui.drawText(new Position(78,30), msg, Color.RED, Color.BLACK);
        }

        updateStartButton();
        updateUpgradeButtons();
        hudViewer.draw(gui, session.getWave(), session.getTotalWaves(), session.getBaseHp(), session.getCoins(),
                TowerType.CLOSE_RANGE.getCost(), TowerType.LONG_RANGE.getCost(), TowerType.AOE.getCost());
    }

    @Override
    public void onMouseClick(Position clickPos) {
        int mapW = session.getMap().getWidth();
        int mapH = session.getMap().getHeight();

        if (clickPos.getX() >= mapW) {
            buttonManager.handleMouseClick(clickPos);
            return;
        }

        //ignore clicks outside the map bounds
        if (clickPos.getX() < 0) return;
        if (clickPos.getY() < 0 || clickPos.getY() >= mapH) return;

        controller.onMapClick(new Position(clickPos.getX(), clickPos.getY()));
    }

    @Override
    public void keyPressed(GUI.ACTION action) {
        switch (action) {
            case MAP1 -> setMapSafe(MapNumber.MAP1);
            case MAP2 -> setMapSafe(MapNumber.MAP2);
            case MAP3 -> setMapSafe(MapNumber.MAP3);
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
        }
    }

    @Override
    protected void setupButtons() {
        Button closerangetowerBtn = new Button(new Position(76, 15), "CLOSE-RANGE", () -> {
            controller.selectTower(TowerType.CLOSE_RANGE);
            System.out.println("Modo de colocação: Close-range Tower (click to preview, click again to place)");
        }, Color.BLACK, Color.WHITE);
        buttonManager.addButton(closerangetowerBtn);

        Button longrangetowerBtn = new Button(new Position(75, 11), "LONG-RANGE ", () -> {
            controller.selectTower(TowerType.LONG_RANGE);
            System.out.println("Modo de colocação: Long-range Tower");
        }, Color.BLACK,Color.WHITE);
        buttonManager.addButton(longrangetowerBtn);

        Button aoetowerBtn = new Button(new Position(75, 15), "    AOE    ", () -> {
            controller.selectTower(TowerType.AOE);
            System.out.println("Modo de colocação: AoE Tower");
        }, Color.BLACK,Color.WHITE);
        buttonManager.addButton(aoetowerBtn);

        dmgUpgradeBtn = new Button(new Position(75, 22), "DAMAGE +", () -> {
            controller.upgradeSelectedDamage();
        }, Color.BLACK, Color.WHITE);
        dmgUpgradeBtn.setVisible(false);
        buttonManager.addButton(dmgUpgradeBtn);

        spdUpgradeBtn = new Button(new Position(75, 24), "ATK SPD +", () -> {
            controller.upgradeSelectedAttackSpeed();
        }, Color.BLACK, Color.WHITE);
        spdUpgradeBtn.setVisible(false);
        buttonManager.addButton(spdUpgradeBtn);

        startBtn = new Button(new Position(78, 33), "START", () -> {
            controller.startWave();
        }, Color.BLACK,Color.WHITE);
        buttonManager.addButton(startBtn);
    }

    private void updateUpgradeButtons() {
        boolean show = controller.shouldShowUpgrades();
        dmgUpgradeBtn.setVisible(show);
        spdUpgradeBtn.setVisible(show);

        if (!show) return;

        Tower t = controller.getSelectedTower();
        if (t == null) return;

        // DAMAGE
        if (!t.canUpgrade(UpgradeType.DAMAGE)) {
            dmgUpgradeBtn.setText("DAMAGE MAX");
            dmgUpgradeBtn.setEnabled(false);
        } else {
            int cost = t.getNextUpgradeCost(UpgradeType.DAMAGE);
            dmgUpgradeBtn.setText("DAMAGE + (" + cost + ")");
            dmgUpgradeBtn.setEnabled(true  );
        }

        // ATTACK SPEED
        if (!t.canUpgrade(UpgradeType.ATTACK_SPEED)) {
            spdUpgradeBtn.setText("ATK SPD MAX");
            spdUpgradeBtn.setEnabled(false);
        } else {
            int cost = t.getNextUpgradeCost(UpgradeType.ATTACK_SPEED);
            spdUpgradeBtn.setText("ATK SPD + (" + cost + ")");
            spdUpgradeBtn.setEnabled(true);
        }
    }

    private void drawSelectedTowerOverlay() {
        // não desenhar durante placement
        if (controller.getPlacingType() != null) return;

        Tower selected = controller.getSelectedTower();
        if (selected == null) return;

        Position c = selected.getPosition();
        rangeOverlayViewer.draw(
                gui,
                session.getMap().getWidth(),
                session.getMap().getHeight(),
                c,
                selected.getRange(),
                Color.GREY
        );
    }

    private void updateStartButton() {
        boolean waveActive = session.getWaveManager().isWaveActive();

        if (waveActive) {
            startBtn.setText("RUNNING");
            startBtn.setEnabled(false);
            startBtn.setVisible(true);
            return;
        }

        startBtn.setText("START");
        startBtn.setEnabled(session.getWaveManager().canStartNextWave());
        startBtn.setVisible(true);
    }

}
