package com.aor.towerdefense.model.tower.upgrade;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

public class UpgradePoliciesTest {

    @Test
    void maxLevelIsThree() {
        assertEquals(3, new CloseRangeUpgradePolicy().maxLevel());
        assertEquals(3, new LongRangeUpgradePolicy().maxLevel());
        assertEquals(3, new AoeUpgradePolicy().maxLevel());
    }

    @Test
    void costRejectsInvalidNextLevel() {
        TowerUpgradePolicy p = new CloseRangeUpgradePolicy();
        assertEquals(Integer.MAX_VALUE, p.cost(UpgradeType.DAMAGE, 0));
        assertEquals(Integer.MAX_VALUE, p.cost(UpgradeType.ATTACK_SPEED, 4));
    }

    @Test
    void multiplierClampsLevelToRange() {
        TowerUpgradePolicy p = new LongRangeUpgradePolicy();

        double at0 = p.multiplier(UpgradeType.DAMAGE, 0);
        double atNeg = p.multiplier(UpgradeType.DAMAGE, -10);
        assertEquals(at0, atNeg);

        double atMax = p.multiplier(UpgradeType.ATTACK_SPEED, 3);
        double above = p.multiplier(UpgradeType.ATTACK_SPEED, 99);
        assertEquals(atMax, above);
    }

    @Test
    void damageAndSpeedMultipliersDiffer() {
        TowerUpgradePolicy p = new AoeUpgradePolicy();
        assertNotEquals(
                p.multiplier(UpgradeType.DAMAGE, 1),
                p.multiplier(UpgradeType.ATTACK_SPEED, 1)
        );
    }
}
