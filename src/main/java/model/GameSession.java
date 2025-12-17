package model.game;

import model.Position;
import model.map.MapModel;
import model.tower.Tower;
import model.tower.TowerFactory;
import model.tower.TowerType;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class GameSession {
    private final MapModel map;
    private final TowerFactory towerFactory;

    private final List<Tower> towers = new ArrayList<>();

    private int coins = 500;
    private int wave = 1;
    private int baseHp = 100;

    public GameSession(MapModel map, TowerFactory towerFactory) {
        this.map = map;
        this.towerFactory = towerFactory;
    }

    public MapModel getMap() { return map; }

    public int getCoins() { return coins; }
    public int getWave() { return wave; }
    public int getBaseHp() { return baseHp; }

    public void addCoins(int amount){
        if (amount > 0) coins += amount;
    }

    public void applyDamage(int damage){
        if (damage > 0) baseHp -= damage;
    }

    public void setWave(int waveNumber){
        if (waveNumber >= 1) this.wave = waveNumber;
    }

    public boolean isGameOver() {
        return baseHp<=0;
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
}
