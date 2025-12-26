package model.tower.upgrade;

public interface TowerUpgradePolicy {
    int maxLevel();

    int cost(UpgradeType type, int nextLevel);

    double multiplier(UpgradeType type, int level);
}
