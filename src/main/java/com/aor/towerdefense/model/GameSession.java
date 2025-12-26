package com.aor.towerdefense.model;

import com.aor.towerdefense.model.enemy.Enemy;
import com.aor.towerdefense.model.map.MapModel;
import com.aor.towerdefense.model.tower.Tower;
import com.aor.towerdefense.model.tower.TowerFactory;
import com.aor.towerdefense.model.tower.TowerType;
import com.aor.towerdefense.model.tower.upgrade.UpgradeType;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class GameSession {
    private final MapModel map;
    private final TowerFactory towerFactory;

    private final Arena arena;
    private final WaveManager waveManager;
    private final TowerAttackSystem towerAttackSystem = new TowerAttackSystem();

    private final List<Tower> towers = new ArrayList<>();

    private int coins;
    private int baseHp;

    private long lastUpdateMs = -1;

    public GameSession(MapModel map, TowerFactory towerFactory, int startingCoins, int startingBaseHp) {
        this.map = map;
        this.towerFactory = towerFactory;
        this.arena = new Arena();
        this.waveManager = new WaveManager(arena, map.getCurrentMap(), map.getPathStrategy());
        this.coins = startingCoins;
        this.baseHp = startingBaseHp;
    }

    public MapModel getMap() {
        return map;
    }

    public Arena getArena() {
        return arena;
    }

    public WaveManager getWaveManager() {
        return waveManager;
    }

    public int getCoins() {
        return coins;
    }

    public int getWave() {
        return waveManager.getCurrentWaveNumber();
    }

    public int getTotalWaves() {
        return waveManager.getTotalWaves();
    }

    public int getBaseHp() {
        return baseHp;
    }

    public List<Tower> getTowersSnapshot() {
        return Collections.unmodifiableList(new ArrayList<>(towers));
    }

    public boolean canPlaceTower(Position p, TowerType type) {
        if (p.getX() <= 0 || p.getX() >= map.getWidth() - 1) return false;
        if (p.getY() <= 0 || p.getY() >= map.getHeight() - 1) return false;

        if (!map.isBuildable(p)) return false;
        if (coins < type.getCost()) return false;

        for (Tower t : towers) {
            if (t.getPosition().equals(p)) return false;
        }

        return true;
    }

    public boolean placeTower(Position p, TowerType type) {
        if (!canPlaceTower(p, type)) return false;

        Tower tower = towerFactory.create(type, p);
        towers.add(tower);

        coins -= type.getCost();
        return true;
    }

    public boolean startNextWave() {
        return waveManager.startNextWave();
    }

    public FrameResult update(long nowMs) {
        if (lastUpdateMs < 0) {
            lastUpdateMs = nowMs;
            return FrameResult.none();
        }

        long dtMs = nowMs - lastUpdateMs;
        lastUpdateMs = nowMs;

        waveManager.update(dtMs);

        arena.moveEnemies(nowMs);

        List<Enemy> enemies = arena.getEnemiesSnapshot();
        towerAttackSystem.update(dtMs, towers, enemies);

        arena.cleanupAndComputeFrameResult();

        int earned = arena.getCoinsEarnedThisFrame();
        int damage = arena.getDamageTakenThisFrame();

        if (earned > 0) coins += earned;
        if (damage > 0) baseHp -= damage;

        boolean baseDestroyed = baseHp <= 0;
        boolean victory = !waveManager.isWaveActive() && !waveManager.hasNextWave() && !baseDestroyed;

        return new FrameResult(earned, damage, baseDestroyed, victory);
    }

    public Tower getTowerAt(Position p) {
        for (Tower t : towers) {
            if (t.getPosition().equals(p)) return t;
        }
        return null;
    }

    public boolean isBetweenWaves() {
        return waveManager.getCurrentWaveNumber() > 0 && !waveManager.isWaveActive();
    }

    public boolean upgradeTower(Tower tower, UpgradeType upgrade) {
        if (tower == null) return false;
        if (!isBetweenWaves()) return false;

        if (!tower.canUpgrade(upgrade)) return false;

        int cost = tower.getNextUpgradeCost(upgrade);
        if (cost < 0 || coins < cost) return false;

        boolean ok = tower.applyUpgrade(upgrade);
        if (ok) coins -= cost;

        return ok;
    }

}
