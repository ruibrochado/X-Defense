package com.aor.towerdefense.model;

import com.aor.towerdefense.model.enemy.Enemy;
import com.aor.towerdefense.model.enemy.EnemyType;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class ArenaTest {

    @Test
    void addEnemyIgnoresNullAndSnapshotsAreImmutable() {
        Arena a = new Arena();
        a.addEnemy(null);
        assertTrue(a.getEnemiesSnapshot().isEmpty());

        a.addEnemy(new Enemy(EnemyType.RED, List.of(new Position(1, 1))));
        assertEquals(1, a.getEnemiesSnapshot().size());

        assertThrows(UnsupportedOperationException.class, () -> a.getEnemiesSnapshot().add(
                new Enemy(EnemyType.RED, List.of(new Position(1, 1)))
        ));
    }

    @Test
    void cleanupRemovesDeadAndReachedEndAndComputesFrameResult() {
        Arena a = new Arena();

        Enemy reachedEnd = new Enemy(EnemyType.RED, List.of(new Position(1, 1)));
        Enemy dead = new Enemy(EnemyType.BLUE, List.of(new Position(2, 2), new Position(3, 2)));
        dead.takeDamage(9999);

        a.addEnemy(reachedEnd);
        a.addEnemy(dead);

        a.cleanupAndComputeFrameResult();

        assertEquals(EnemyType.RED.getMaxHealth(), a.getDamageTakenThisFrame());
        assertEquals(EnemyType.BLUE.getReward(), a.getCoinsEarnedThisFrame());
        assertFalse(a.hasEnemiesOnField());
    }

    @Test
    void moveEnemiesDelegatesToEnemyMove() {
        Arena a = new Arena();
        Enemy e = new Enemy(EnemyType.GREEN, List.of(new Position(1, 1), new Position(2, 1)));
        a.addEnemy(e);

        long t = 10_000;
        a.moveEnemies(t);
        assertEquals(new Position(2, 1), e.getPosition());
    }
}
