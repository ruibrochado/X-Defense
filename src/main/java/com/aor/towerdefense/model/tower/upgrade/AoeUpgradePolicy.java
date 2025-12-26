package com.aor.towerdefense.model.tower.upgrade;

public class AoeUpgradePolicy implements TowerUpgradePolicy {
    private static final int MAX = 3;

    private static final double[] DMG_MUL = {1.00, 1.20, 1.42, 1.68};
    private static final double[] SPD_MUL = {1.00, 1.10, 1.22, 1.35};

    private static final int[] DMG_COST = {0, 65, 115, 180};
    private static final int[] SPD_COST = {0, 60, 105, 165};

    @Override
    public int maxLevel() {
        return MAX;
    }

    @Override
    public int cost(UpgradeType type, int nextLevel) {
        if (nextLevel < 1 || nextLevel > MAX) return Integer.MAX_VALUE;
        return type == UpgradeType.DAMAGE ? DMG_COST[nextLevel] : SPD_COST[nextLevel];
    }

    @Override
    public double multiplier(UpgradeType type, int level) {
        int lv = Math.max(0, Math.min(MAX, level));
        return type == UpgradeType.DAMAGE ? DMG_MUL[lv] : SPD_MUL[lv];
    }
}
