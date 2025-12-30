package com.aor.towerdefense.model.enemy;

import com.aor.towerdefense.model.Position;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class EnemyTest {

    @Test
    void takeDamageGuardsAndClamps() {
        Enemy e = new Enemy(EnemyType.RED, List.of(new Position(1, 1), new Position(2, 1)));

        int initial = e.getHealth();
        e.takeDamage(0);
        assertEquals(initial, e.getHealth());

        e.takeDamage(-3);
        assertEquals(initial, e.getHealth());

        e.takeDamage(9999);
        assertEquals(0, e.getHealth());
        assertTrue(e.isDead());

        e.takeDamage(5);
        assertEquals(0, e.getHealth());
    }

    @Test
    void movesOnlyWhenDelayPassed() {
        List<Position> path = List.of(
                new Position(1, 1),
                new Position(2, 1),
                new Position(3, 1)
        );
        Enemy e = new Enemy(EnemyType.RED, path);

        long t0 = 1_000;
        e.move(t0);
        assertEquals(new Position(2, 1), e.getPosition());

        e.move(t0);
        assertEquals(new Position(2, 1), e.getPosition());

        long t1 = t0 + EnemyType.RED.getMoveDelay() - 1;
        e.move(t1);
        assertEquals(new Position(2, 1), e.getPosition());

        long t2 = t0 + EnemyType.RED.getMoveDelay();
        e.move(t2);
        assertEquals(new Position(3, 1), e.getPosition());
        assertTrue(e.hasReachedEnd());
    }

    @Test
    void reachedEndTrueForSingleTilePath() {
        Enemy e = new Enemy(EnemyType.GREEN, List.of(new Position(5, 5)));
        assertTrue(e.hasReachedEnd());
        assertFalse(e.isDead());
    }
}
