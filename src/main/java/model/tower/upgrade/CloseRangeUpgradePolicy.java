package model.tower.upgrade;

public class CloseRangeUpgradePolicy implements TowerUpgradePolicy {
    private static final int MAX = 3;

    private static final double[] DMG_MUL = {1.00, 1.35, 1.70, 2.10};
    private static final double[] SPD_MUL = {1.00, 1.25, 1.55, 1.95};

    private static final int[] DMG_COST = {0, 40, 70, 110};
    private static final int[] SPD_COST = {0, 35, 60, 95};

    @Override public int maxLevel() { return MAX; }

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
