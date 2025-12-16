package model.tower;

import viewer.Color;
import model.tower.strategy.*;

public enum TowerType {
    CLOSE_RANGE(Color.GREEN, 2, 4, 2.0, 50, new CloseAttack()),
    LONG_RANGE(Color.BLUE1, 8, 2, 1.0,75, new LongAttack()),
    AOE(Color.RED, 5, 3, 0.8, 90, new AOEAttack());

    private final Color color;
    private final int range;
    private final int baseDamage;
    private final double baseAttacksPerSecond;
    private final int cost;
    private final AttackStrategy attack;


    TowerType(Color color, int range, int baseDamage, double baseAttacksPerSecond, int cost, AttackStrategy attack) {
        this.color = color;
        this.range = range;
        this.baseDamage = baseDamage;
        this.baseAttacksPerSecond = baseAttacksPerSecond;
        this.cost = cost;
        this.attack = attack;
    }

    public Color getColor() { return color; }
    public int getRange() { return range; }
    public int getBaseDamage() { return baseDamage; }
    public double getBaseAttacksPerSecond() { return baseAttacksPerSecond; }
    public int getCost() { return cost; }
    public AttackStrategy getAttack() { return attack; }
}

