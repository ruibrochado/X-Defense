package com.aor.towerdefense.model.tower.strategy;

import com.aor.towerdefense.model.Position;
import com.aor.towerdefense.model.enemy.Enemy;
import com.aor.towerdefense.model.enemy.EnemyType;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class LongRangeTest {

    @Test
    void selectTargets_returnsExactlyOneLivingEnemyInRange_andNotEmpty() {
        LongAttack attack = new LongAttack();

        Position towerPos = new Position(10, 10);
        int range = 8;

        Enemy in1 = new Enemy(EnemyType.RED, List.of(new Position(10, 18)));
        Enemy in2 = new Enemy(EnemyType.GREEN, List.of(new Position(14, 13)));

        Enemy out = new Enemy(EnemyType.RED, List.of(new Position(19, 10)));

        Enemy dead = new Enemy(EnemyType.RED, List.of(new Position(12, 10)));
        dead.takeDamage(1_000_000);

        List<Enemy> targets = attack.selectTargets(towerPos, range, List.of(in1, in2, out, dead));

        assertFalse(targets.isEmpty());
        assertEquals(1, targets.size());

        Enemy chosen = targets.get(0);

        assertTrue(chosen == in1 || chosen == in2);
        assertNotSame(out, chosen);
        assertNotSame(dead, chosen);
    }
}
