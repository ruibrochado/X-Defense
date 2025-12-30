package com.aor.towerdefense.model;

import com.aor.towerdefense.model.enemy.EnemyType;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class WaveTest {

    @Test
    void addEnemyAddsCorrectCount() {
        Wave w = new Wave()
                .addEnemy(EnemyType.RED, 3)
                .addEnemy(EnemyType.BLUE, 2);

        assertEquals(5, w.getEnemyList().size());
        assertEquals(EnemyType.RED, w.getEnemyList().get(0));
    }
}
