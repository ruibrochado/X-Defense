package com.aor.towerdefense.model.enemy;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class EnemyTypeTest {

    @Test
    void moveDelayMatchesSpeed() {
        assertEquals(1000 / EnemyType.RED.getSpeed(), EnemyType.RED.getMoveDelay());
        assertEquals(1000 / EnemyType.YELLOW.getSpeed(), EnemyType.YELLOW.getMoveDelay());
    }

    @Test
    void gettersExposeConfiguredValues() {
        assertTrue(EnemyType.BLUE.getMaxHealth() > 0);
        assertTrue(EnemyType.GREEN.getReward() > 0);
        assertTrue(EnemyType.YELLOW.getSpeed() > 0);
    }
}
