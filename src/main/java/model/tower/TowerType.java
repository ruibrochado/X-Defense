package model.tower;

import viewer.Color;

public enum TowerType {
    CLOSE_RANGE(Color.GREEN, 2, 4, 2.0),
    LONG_RANGE(Color.BLUE1, 8, 2, 1.0),
    AOE(Color.RED, 5, 3, 0.8);

    private final Color color;
    private final int range;
    private final int baseDamage;
    private final double baseAttacksPerSecond;

    TowerType(Color color, int range, int baseDamage, double baseAttacksPerSecond) {
        this.color = color;
        this.range = range;
        this.baseDamage = baseDamage;
        this.baseAttacksPerSecond = baseAttacksPerSecond;
    }

    public Color getColor() { return color; }
    public int getRange() { return range; }
    public int getBaseDamage() { return baseDamage; }
    public double getBaseAttacksPerSecond() { return baseAttacksPerSecond; }
}
