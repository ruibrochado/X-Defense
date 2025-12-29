package com.aor.towerdefense.model.tower;

import com.aor.towerdefense.model.Element;
import com.aor.towerdefense.model.Position;
import com.aor.towerdefense.model.enemy.Enemy;
import com.aor.towerdefense.model.tower.strategy.AttackStrategy;
import com.aor.towerdefense.model.tower.upgrade.UpgradeType;

import java.util.List;

public class Tower extends Element {
    protected final TowerType type;
    private final AttackStrategy attack;

    private int damageLevel = 0;
    private int attackSpeedLevel = 0;
    private long cooldownMs = 0;

    protected Tower(Position pos, TowerType type) {
        super(pos);
        this.type = type;
        this.attack = type.getAttack();
    }

    public TowerType getType() {
        return type;
    }

    public int getRange() {
        return type.getRange();
    }

    private long attackIntervalMs() {
        double aps = getEffectiveAttacksPerSecond();
        if (aps <= 0) return Long.MAX_VALUE;
        return Math.max(1L, Math.round(1000.0 / aps));
    }

    public void update(long dtMs, List<Enemy> enemies) {
        if (cooldownMs > 0) cooldownMs -= dtMs;
        if (cooldownMs > 0) return;

        boolean attacked = tryAttack(enemies);
        if (attacked) cooldownMs = attackIntervalMs();
        else cooldownMs = 0;
    }

    private boolean tryAttack(List<Enemy> enemies) {
        List<Enemy> targets = attack.selectTargets(position, getRange(), enemies);
        if (targets.isEmpty()) return false;

        int dmg = getEffectiveDamage();
        for (Enemy e : targets) e.takeDamage(dmg);
        return true;
    }

    public int getDamageLevel() {
        return damageLevel;
    }

    public int getAttackSpeedLevel() {
        return attackSpeedLevel;
    }

    public boolean canUpgrade(UpgradeType upgrade) {
        int max = type.getUpgrades().maxLevel();
        return (upgrade == UpgradeType.DAMAGE ? damageLevel : attackSpeedLevel) < max;
    }

    public int getNextUpgradeCost(UpgradeType upgrade) {
        if (!canUpgrade(upgrade)) return -1;
        int nextLevel = (upgrade == UpgradeType.DAMAGE ? damageLevel : attackSpeedLevel) + 1;
        return type.getUpgrades().cost(upgrade, nextLevel);
    }

    public boolean applyUpgrade(UpgradeType upgrade) {
        if (!canUpgrade(upgrade)) return false;
        if (upgrade == UpgradeType.DAMAGE) damageLevel++;
        else attackSpeedLevel++;
        return true;
    }

    public int getEffectiveDamage() {
        double mul = type.getUpgrades().multiplier(UpgradeType.DAMAGE, damageLevel);
        int dmg = (int) Math.round(type.getBaseDamage() * mul);
        return Math.max(1, dmg);
    }

    public double getEffectiveAttacksPerSecond() {
        double mul = type.getUpgrades().multiplier(UpgradeType.ATTACK_SPEED, attackSpeedLevel);
        double aps = type.getBaseAttacksPerSecond() * mul;
        return Math.max(0.01, aps);
    }
}
