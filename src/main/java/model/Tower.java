package model;

public abstract class Tower extends Element {
    protected final int range;
    protected final int damage;
    protected final double attacksPerSecond;

    private double cooldown = 0.0;

    protected Tower(Position pos, int range, int damage, double attacksPerSecond) {
        super(pos);
        this.range = range;
        this.damage = damage;
        this.attacksPerSecond = attacksPerSecond;
    }

    protected Tower(int x, int y, int range, int damage, double attacksPerSecond) {
        this(new Position(x,y), range, damage, attacksPerSecond);
    }

    public void update(double dt, java.util.List<Enemy> enemies) {
        cooldown -= dt;
        if (cooldown > 0) return;

        // Let subclasses decide how to attack
        boolean attacked = tryAttack(enemies);

        if (attacked) cooldown = 1.0 / attacksPerSecond;
    }

    protected abstract boolean tryAttack(java.util.List<Enemy> enemies);

    protected boolean isInRange(Position target) {
        int dx = target.getX() - position.getX();
        int dy = target.getY() - position.getY();
        return dx * dx + dy * dy <= range * range;
    }

    public int getRange() { return range; }
}
