package com.aor.towerdefense.model.tower;

import com.aor.towerdefense.model.tower.strategy.AOEAttack;
import com.aor.towerdefense.model.tower.strategy.AttackStrategy;
import com.aor.towerdefense.model.tower.strategy.CloseAttack;
import com.aor.towerdefense.model.tower.strategy.LongAttack;
import com.aor.towerdefense.model.tower.upgrade.AoeUpgradePolicy;
import com.aor.towerdefense.model.tower.upgrade.CloseRangeUpgradePolicy;
import com.aor.towerdefense.model.tower.upgrade.LongRangeUpgradePolicy;
import com.aor.towerdefense.model.tower.upgrade.TowerUpgradePolicy;

public enum TowerType {
    CLOSE_RANGE(2, 6, 2.0, 70, new CloseAttack(), new CloseRangeUpgradePolicy()),
    LONG_RANGE(8, 4, 1.1, 105, new LongAttack(), new LongRangeUpgradePolicy()),
    AOE(5, 2, 0.7, 130, new AOEAttack(), new AoeUpgradePolicy());

    private final int range;
    private final int baseDamage;
    private final double baseAttacksPerSecond;
    private final int cost;
    private final AttackStrategy attack;
    private final TowerUpgradePolicy upgrades;

    TowerType(int range, int baseDamage, double baseAttacksPerSecond, int cost, AttackStrategy attack, TowerUpgradePolicy upgrades) {
        this.range = range;
        this.baseDamage = baseDamage;
        this.baseAttacksPerSecond = baseAttacksPerSecond;
        this.cost = cost;
        this.attack = attack;
        this.upgrades = upgrades;
    }

    public int getRange() {
        return range;
    }

    public int getBaseDamage() {
        return baseDamage;
    }

    public double getBaseAttacksPerSecond() {
        return baseAttacksPerSecond;
    }

    public int getCost() {
        return cost;
    }

    public AttackStrategy getAttack() {
        return attack;
    }

    public TowerUpgradePolicy getUpgrades() {
        return upgrades;
    }
}

