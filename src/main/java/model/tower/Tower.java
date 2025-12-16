package model.tower;

import model.Element;
import model.Enemy;
import model.Position;

public abstract class Tower extends Element {
    protected final TowerType type;

    protected int damage;
    protected double attacksPerSecond;

    private double cooldown = 0.0;

    protected Tower(Position pos, TowerType type) {
        super(pos);
        this.type = type;
        this.damage = type.getBaseDamage();
        this.attacksPerSecond = type.getBaseAttacksPerSecond();
    }

    public TowerType getType() { return type; }
    public int getRange() { return type.getRange(); }

    public void update(double dt, java.util.List<Enemy> enemies) {
        cooldown -= dt;
        if (cooldown > 0) return;

        boolean attacked = tryAttack(enemies);
        if (attacked) cooldown = 1.0 / attacksPerSecond;
    }

    protected abstract boolean tryAttack(java.util.List<Enemy> enemies);

    protected boolean isInRange(Position target) {
        int dx = target.getX() - position.getX();
        int dy = target.getY() - position.getY();
        return dx * dx + dy * dy <= getRange() * getRange();
    }
}
