package com.aor.towerdefense.model.enemy;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

class EnemyTypeTest {

    @Test
    void moveDelayIsPositiveAndDecreasesWhenEnemyIsFaster() {
        assertTrue(EnemyType.RED.getMoveDelay() > 0);
        assertTrue(EnemyType.YELLOW.getMoveDelay() > 0);

        assertTrue(EnemyType.YELLOW.getMoveDelay() < EnemyType.RED.getMoveDelay());
    }

    @Test
    void gettersExposeConfiguredValues() {
        assertTrue(EnemyType.BLUE.getMaxHealth() > 0);
        assertTrue(EnemyType.GREEN.getReward() > 0);
        assertTrue(EnemyType.YELLOW.getMoveDelay() > 0);
    }
}
