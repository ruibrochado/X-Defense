package com.aor.towerdefense.model.tower.upgrade;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

public class LongRangeUpgradePolicyTest {

    @Test
    void costCoversInvalidAndValidLevelsForBothTypes() {
        LongRangeUpgradePolicy p = new LongRangeUpgradePolicy();

        assertEquals(Integer.MAX_VALUE, p.cost(UpgradeType.DAMAGE, 0));
        assertEquals(Integer.MAX_VALUE, p.cost(UpgradeType.DAMAGE, -1));
        assertEquals(Integer.MAX_VALUE, p.cost(UpgradeType.DAMAGE, 4));

        assertEquals(Integer.MAX_VALUE, p.cost(UpgradeType.ATTACK_SPEED, 0));
        assertEquals(Integer.MAX_VALUE, p.cost(UpgradeType.ATTACK_SPEED, 10));

        assertEquals(55, p.cost(UpgradeType.DAMAGE, 1));
        assertEquals(95, p.cost(UpgradeType.DAMAGE, 2));
        assertEquals(150, p.cost(UpgradeType.DAMAGE, 3));

        assertEquals(50, p.cost(UpgradeType.ATTACK_SPEED, 1));
        assertEquals(90, p.cost(UpgradeType.ATTACK_SPEED, 2));
        assertEquals(140, p.cost(UpgradeType.ATTACK_SPEED, 3));

        assertNotEquals(p.cost(UpgradeType.DAMAGE, 1), p.cost(UpgradeType.ATTACK_SPEED, 1));
        assertNotEquals(p.cost(UpgradeType.DAMAGE, 3), p.cost(UpgradeType.ATTACK_SPEED, 3));
    }

    @Test
    void multiplierReturnsExpectedValuesAndClampsLevel() {
        LongRangeUpgradePolicy p = new LongRangeUpgradePolicy();

        assertEquals(1.00, p.multiplier(UpgradeType.DAMAGE, 0), 1e-9);
        assertEquals(1.25, p.multiplier(UpgradeType.DAMAGE, 1), 1e-9);
        assertEquals(1.55, p.multiplier(UpgradeType.DAMAGE, 2), 1e-9);
        assertEquals(1.90, p.multiplier(UpgradeType.DAMAGE, 3), 1e-9);

        assertEquals(1.00, p.multiplier(UpgradeType.ATTACK_SPEED, 0), 1e-9);
        assertEquals(1.12, p.multiplier(UpgradeType.ATTACK_SPEED, 1), 1e-9);
        assertEquals(1.28, p.multiplier(UpgradeType.ATTACK_SPEED, 2), 1e-9);
        assertEquals(1.48, p.multiplier(UpgradeType.ATTACK_SPEED, 3), 1e-9);

        assertEquals(1.00, p.multiplier(UpgradeType.DAMAGE, -50), 1e-9);
        assertEquals(1.90, p.multiplier(UpgradeType.DAMAGE, 999), 1e-9);

        assertEquals(1.00, p.multiplier(UpgradeType.ATTACK_SPEED, -3), 1e-9);
        assertEquals(1.48, p.multiplier(UpgradeType.ATTACK_SPEED, 1000), 1e-9);

        assertNotEquals(0.0, p.multiplier(UpgradeType.DAMAGE, 1), 1e-12);
        assertNotEquals(0.0, p.multiplier(UpgradeType.ATTACK_SPEED, 1), 1e-12);

        assertNotEquals(
                p.multiplier(UpgradeType.DAMAGE, 1),
                p.multiplier(UpgradeType.ATTACK_SPEED, 1),
                1e-12
        );
    }
}
