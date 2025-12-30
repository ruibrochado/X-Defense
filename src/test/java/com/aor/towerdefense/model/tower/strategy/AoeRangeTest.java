package com.aor.towerdefense.model.tower.strategy;

import com.aor.towerdefense.model.Position;
import com.aor.towerdefense.model.enemy.Enemy;
import com.aor.towerdefense.model.enemy.EnemyType;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class AoeRangeTest {

    @Test
    void selectTargets_returnsLivingEnemiesInRange_andIncludesBoundary() {
        AOEAttack attack = new AOEAttack();

        Position towerPos = new Position(10, 10);
        int range = 5;

        Enemy inBoundary1 = new Enemy(EnemyType.RED, List.of(new Position(10, 15)));
        Enemy inBoundary2 = new Enemy(EnemyType.GREEN, List.of(new Position(13, 14)));
        Enemy outOfRange = new Enemy(EnemyType.RED, List.of(new Position(16, 10)));

        Enemy deadInRange = new Enemy(EnemyType.RED, List.of(new Position(12, 10)));
        deadInRange.takeDamage(1_000_000);

        List<Enemy> targets = attack.selectTargets(towerPos, range, List.of(
                inBoundary1, inBoundary2, outOfRange, deadInRange));

        assertTrue(targets.contains(inBoundary1));
        assertTrue(targets.contains(inBoundary2));
        assertFalse(targets.contains(outOfRange));
        assertFalse(targets.contains(deadInRange));
        assertEquals(2, targets.size());
    }
}
