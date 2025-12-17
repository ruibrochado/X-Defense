package model.tower;

import model.Element;
import model.enemy.Enemy;
import model.Position;
import model.tower.strategy.AttackStrategy;

import java.util.List;

public class Tower extends Element {
    protected final TowerType type;
    protected int damage;
    private final double attacksPerSecond;
    private final AttackStrategy attack;

    private long cooldownMs = 0;

    protected Tower(Position pos, TowerType type) {
        super(pos);
        this.type = type;
        this.damage = type.getBaseDamage();
        this.attacksPerSecond = type.getBaseAttacksPerSecond();
        this.attack = type.getAttack();
    }

    public TowerType getType() { return type; }
    public int getRange() { return type.getRange(); }

    private long attackIntervalMs() {
        if (attacksPerSecond <= 0) return Long.MAX_VALUE;
        return Math.max(1L, Math.round(1000.0 / attacksPerSecond));
    }

    public void update(long dtMs,List<Enemy> enemies) {
        if (cooldownMs > 0) cooldownMs -= dtMs;
        if (cooldownMs > 0) return;

        boolean attacked = tryAttack(enemies);
        if (attacked) cooldownMs = attackIntervalMs();
        else cooldownMs = 0;
    }

    private boolean tryAttack(List<Enemy> enemies){
        List<Enemy> targets = attack.selectTargets(position, getRange(), enemies);
        if (targets.isEmpty()) return false;

        for (Enemy e : targets) e.takeDamage(damage);
        return true;
    };


}
