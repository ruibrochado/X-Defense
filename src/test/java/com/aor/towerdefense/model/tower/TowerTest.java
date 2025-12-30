package com.aor.towerdefense.model.tower;

import com.aor.towerdefense.model.Position;
import com.aor.towerdefense.model.enemy.Enemy;
import com.aor.towerdefense.model.enemy.EnemyType;
import com.aor.towerdefense.model.tower.upgrade.UpgradeType;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class TowerTest {

    @Test
    void canUpgradeAndCostsBehave() {
        Tower t = new TowerFactory().create(TowerType.CLOSE_RANGE, new Position(5, 5));

        assertTrue(t.canUpgrade(UpgradeType.DAMAGE));
        assertTrue(t.getNextUpgradeCost(UpgradeType.DAMAGE) > 0);

        for (int i = 0; i < 3; i++) {
            assertTrue(t.applyUpgrade(UpgradeType.DAMAGE));
        }
        assertFalse(t.canUpgrade(UpgradeType.DAMAGE));
        assertEquals(-1, t.getNextUpgradeCost(UpgradeType.DAMAGE));
        assertFalse(t.applyUpgrade(UpgradeType.DAMAGE));
    }

    @Test
    void effectiveStatsIncreaseWithUpgrades() {
        Tower t = new TowerFactory().create(TowerType.LONG_RANGE, new Position(10, 10));

        int dmg0 = t.getEffectiveDamage();
        double aps0 = t.getEffectiveAttacksPerSecond();

        t.applyUpgrade(UpgradeType.DAMAGE);
        t.applyUpgrade(UpgradeType.ATTACK_SPEED);

        assertTrue(t.getEffectiveDamage() >= dmg0);
        assertTrue(t.getEffectiveAttacksPerSecond() >= aps0);
    }

    @Test
    void updateAttacksThenRespectsCooldown() {
        Tower t = new TowerFactory().create(TowerType.CLOSE_RANGE, new Position(5, 5));
        Enemy e = new Enemy(EnemyType.RED, List.of(new Position(5, 5), new Position(6, 5)));

        int hp0 = e.getHealth();

        t.update(16, List.of(e));
        assertTrue(e.getHealth() < hp0);

        int hp1 = e.getHealth();
        t.update(100, List.of(e));
        assertEquals(hp1, e.getHealth());

        t.update(1000, List.of(e));
        assertTrue(e.getHealth() < hp1);
    }

    @Test
    void updateDoesNothingWhenNoTargets() {
        Tower t = new TowerFactory().create(TowerType.CLOSE_RANGE, new Position(0, 0));
        Enemy e = new Enemy(EnemyType.RED, List.of(new Position(50, 50), new Position(51, 50)));

        int hp0 = e.getHealth();
        t.update(1000, List.of(e));
        assertEquals(hp0, e.getHealth());
    }

    @Test
    void whenNoTargetsTowerMustNotEnterCooldownAndMustAttackImmediatelyWhenTargetAppears() {
        Tower t = new TowerFactory().create(TowerType.CLOSE_RANGE, new Position(10, 10));

        t.update(0, List.of());

        Enemy inRange = new Enemy(EnemyType.RED, List.of(new Position(10, 10), new Position(11, 10)));
        int hp0 = inRange.getHealth();

        t.update(0, List.of(inRange));

        assertTrue(inRange.getHealth() < hp0);
    }

    @Test
    void getNextUpgradeCostMustUseCorrectBranchDamageVsAttackSpeed() {
        Tower t = new TowerFactory().create(TowerType.CLOSE_RANGE, new Position(5, 5));

        assertEquals(0, t.getAttackSpeedLevel());

        assertTrue(t.applyUpgrade(UpgradeType.DAMAGE));
        assertEquals(1, t.getDamageLevel());
        assertEquals(0, t.getAttackSpeedLevel());

        int expectedSpeedLv1 = t.getType().getUpgrades().cost(UpgradeType.ATTACK_SPEED, 1);
        assertEquals(expectedSpeedLv1, t.getNextUpgradeCost(UpgradeType.ATTACK_SPEED));

        int expectedDamageLv2 = t.getType().getUpgrades().cost(UpgradeType.DAMAGE, 2);
        assertEquals(expectedDamageLv2, t.getNextUpgradeCost(UpgradeType.DAMAGE));
    }

    @Test
    void applyUpgradeAttackSpeedMustIncrementLevel() {
        Tower t = new TowerFactory().create(TowerType.CLOSE_RANGE, new Position(5, 5));

        assertEquals(0, t.getAttackSpeedLevel());
        assertTrue(t.applyUpgrade(UpgradeType.ATTACK_SPEED));
        assertEquals(1, t.getAttackSpeedLevel());
    }

    static class ZeroApsTower extends Tower {
        ZeroApsTower(Position pos) {
            super(pos, TowerType.CLOSE_RANGE);
        }

        @Override
        public double getEffectiveAttacksPerSecond() {
            return 0.0;
        }
    }

    @Test
    void nonPositiveAttacksPerSecondMustCreateHugeCooldownSoItAttacksOnlyOnce() {
        Tower t = new ZeroApsTower(new Position(20, 20));

        Enemy e = new Enemy(EnemyType.RED, List.of(new Position(20, 20), new Position(21, 20)));
        int hp0 = e.getHealth();

        t.update(0, List.of(e));
        int hp1 = e.getHealth();
        assertTrue(hp1 < hp0);

        t.update(1_000_000, List.of(e));
        assertEquals(hp1, e.getHealth());
    }

    @Test
    void negativeDtKillsCooldownBoundaryMutantByMakingCooldownObservable() {
        Tower t = new TowerFactory().create(TowerType.CLOSE_RANGE, new Position(30, 30));

        t.update(-1, List.of());

        Enemy inRange = new Enemy(EnemyType.RED, List.of(new Position(30, 30), new Position(31, 30)));
        int hp0 = inRange.getHealth();

        t.update(0, List.of(inRange));

        assertTrue(inRange.getHealth() < hp0);
    }
}
