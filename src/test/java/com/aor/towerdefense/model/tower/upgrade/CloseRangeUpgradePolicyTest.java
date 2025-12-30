package com.aor.towerdefense.model.tower.upgrade;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

public class CloseRangeUpgradePolicyTest {

    @Test
    void costRejectsOutsideRangeAndAcceptsBoundaries() {
        CloseRangeUpgradePolicy p = new CloseRangeUpgradePolicy();

        assertEquals(Integer.MAX_VALUE, p.cost(UpgradeType.DAMAGE, 0));
        assertEquals(Integer.MAX_VALUE, p.cost(UpgradeType.ATTACK_SPEED, 4));

        assertNotEquals(Integer.MAX_VALUE, p.cost(UpgradeType.DAMAGE, 1));
        assertEquals(40, p.cost(UpgradeType.DAMAGE, 1));

        assertNotEquals(Integer.MAX_VALUE, p.cost(UpgradeType.ATTACK_SPEED, 3));
        assertEquals(115, p.cost(UpgradeType.ATTACK_SPEED, 3));
    }

    @Test
    void costUsesCorrectTablePerUpgradeType() {
        CloseRangeUpgradePolicy p = new CloseRangeUpgradePolicy();

        assertEquals(80, p.cost(UpgradeType.DAMAGE, 2));
        assertEquals(70, p.cost(UpgradeType.ATTACK_SPEED, 2));
        assertNotEquals(p.cost(UpgradeType.DAMAGE, 2), p.cost(UpgradeType.ATTACK_SPEED, 2));
    }

    @Test
    void multiplierUsesCorrectTablePerUpgradeType() {
        CloseRangeUpgradePolicy p = new CloseRangeUpgradePolicy();

        assertEquals(1.30, p.multiplier(UpgradeType.DAMAGE, 1), 1e-9);
        assertEquals(1.15, p.multiplier(UpgradeType.ATTACK_SPEED, 1), 1e-9);
        assertNotEquals(
                p.multiplier(UpgradeType.DAMAGE, 1),
                p.multiplier(UpgradeType.ATTACK_SPEED, 1)
        );
    }
}
