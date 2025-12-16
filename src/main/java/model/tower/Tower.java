package model.tower;

import model.Element;
import model.Enemy;
import model.Position;
import model.tower.strategy.AttackStrategy;

import java.util.List;

public class Tower extends Element {
    protected final TowerType type;
    protected int damage;
    private final double attacksPerSecond;
    private final AttackStrategy attack;

    private double cooldown = 0.0;

    protected Tower(Position pos, TowerType type) {
        super(pos);
        this.type = type;
        this.damage = type.getBaseDamage();
        this.attacksPerSecond = type.getBaseAttacksPerSecond();
        this.attack = type.getAttack();
    }

    public TowerType getType() { return type; }
    public int getRange() { return type.getRange(); }

    public void update(double dt,List<Enemy> enemies) {
        cooldown -= dt;
        if (cooldown > 0) return;

        boolean attacked = tryAttack(enemies);
        if (attacked) cooldown = 1.0 / attacksPerSecond;
    }

    private boolean tryAttack(List<Enemy> enemies){
        List<Enemy> targets = attack.selectTargets(position, getRange(), enemies);
        if (targets.isEmpty()) return false;

        for (Enemy e : targets) e.takeDamage(damage);
        return true;
    };


}
