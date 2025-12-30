package com.aor.towerdefense.model.tower.upgrade;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class AoeUpgradePolicyTest {

    @Test
    void maxLevelIsThree() {
        AoeUpgradePolicy p = new AoeUpgradePolicy();
        assertEquals(3, p.maxLevel());
    }

    @Test
    void costReturnsExpectedValuesForDamageAndSpeed() {
        AoeUpgradePolicy p = new AoeUpgradePolicy();

        assertEquals(65, p.cost(UpgradeType.DAMAGE, 1));
        assertEquals(115, p.cost(UpgradeType.DAMAGE, 2));
        assertEquals(180, p.cost(UpgradeType.DAMAGE, 3));

        assertEquals(60, p.cost(UpgradeType.ATTACK_SPEED, 1));
        assertEquals(105, p.cost(UpgradeType.ATTACK_SPEED, 2));
        assertEquals(165, p.cost(UpgradeType.ATTACK_SPEED, 3));
    }

    @Test
    void costRejectsInvalidLevelsWithMaxValue() {
        AoeUpgradePolicy p = new AoeUpgradePolicy();

        assertEquals(Integer.MAX_VALUE, p.cost(UpgradeType.DAMAGE, 0));
        assertEquals(Integer.MAX_VALUE, p.cost(UpgradeType.DAMAGE, -1));
        assertEquals(Integer.MAX_VALUE, p.cost(UpgradeType.DAMAGE, 4));

        assertEquals(Integer.MAX_VALUE, p.cost(UpgradeType.ATTACK_SPEED, 0));
        assertEquals(Integer.MAX_VALUE, p.cost(UpgradeType.ATTACK_SPEED, 99));
    }

    @Test
    void multiplierReturnsExactExpectedValuesAndDoesNotSwapArrays() {
        AoeUpgradePolicy p = new AoeUpgradePolicy();

        assertEquals(1.20, p.multiplier(UpgradeType.DAMAGE, 1), 1e-9);
        assertEquals(1.42, p.multiplier(UpgradeType.DAMAGE, 2), 1e-9);
        assertEquals(1.68, p.multiplier(UpgradeType.DAMAGE, 3), 1e-9);

        assertEquals(1.10, p.multiplier(UpgradeType.ATTACK_SPEED, 1), 1e-9);
        assertEquals(1.22, p.multiplier(UpgradeType.ATTACK_SPEED, 2), 1e-9);
        assertEquals(1.35, p.multiplier(UpgradeType.ATTACK_SPEED, 3), 1e-9);
    }

    @Test
    void multiplierClampsLevelToRange() {
        AoeUpgradePolicy p = new AoeUpgradePolicy();

        assertEquals(1.00, p.multiplier(UpgradeType.DAMAGE, -10), 1e-9);
        assertEquals(1.00, p.multiplier(UpgradeType.ATTACK_SPEED, -10), 1e-9);

        assertEquals(1.68, p.multiplier(UpgradeType.DAMAGE, 999), 1e-9);
        assertEquals(1.35, p.multiplier(UpgradeType.ATTACK_SPEED, 999), 1e-9);
    }
}
