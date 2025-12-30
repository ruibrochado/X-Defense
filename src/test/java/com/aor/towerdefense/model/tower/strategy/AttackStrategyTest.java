package com.aor.towerdefense.model.tower.strategy;

import com.aor.towerdefense.model.Position;
import com.aor.towerdefense.model.enemy.Enemy;
import com.aor.towerdefense.model.enemy.EnemyType;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class AttackStrategyTest {

    private final AttackStrategy strategy = new AttackStrategy() {
        @Override
        public List<Enemy> selectTargets(Position towerPos, int range, List<Enemy> enemies) {
            return List.of();
        }
    };

    private static Enemy enemyAt(int x, int y) {
        return new Enemy(EnemyType.RED, List.of(new Position(x, y)));
    }

    @Test
    void livingInRange_includesEnemyAtExactRangeBoundary_andExcludesOutside() {
        Position tower = new Position(0, 0);
        int range = 3; // r2 esperado = 9 (se virar /, r2 vira 1 e o teste falha)

        Enemy onBoundary = enemyAt(3, 0);   // dist2 = 9, tem de entrar (mata <= -> <)
        Enemy inside = enemyAt(1, 1);       // dist2 = 2, entra
        Enemy outside = enemyAt(4, 0);      // dist2 = 16, sai

        List<Enemy> out = strategy.livingInRange(tower, range, List.of(onBoundary, inside, outside));

        assertEquals(2, out.size());
        assertTrue(out.contains(onBoundary));
        assertTrue(out.contains(inside));
        assertFalse(out.contains(outside));
    }

    @Test
    void pickClosest_breaksTiesByFirstEncountered() {
        Position tower = new Position(0, 0);
        int range = 5;

        // ambos dist2 = 2
        Enemy first = enemyAt(1, 1);
        Enemy second = enemyAt(-1, 1);

        List<Enemy> picked = strategy.pickOneInRange(tower, range, List.of(first, second), true);

        assertEquals(1, picked.size());
        assertSame(first, picked.get(0)); // mata a mutação < -> <= (que escolheria o segundo)
    }

    @Test
    void pickFarthest_breaksTiesByFirstEncountered_andCoversElseBranch() {
        Position tower = new Position(0, 0);
        int range = 5;

        // empate no mais distante: ambos dist2 = 9
        Enemy firstFar = enemyAt(3, 0);
        Enemy secondFar = enemyAt(0, 3);
        Enemy near = enemyAt(1, 0);

        List<Enemy> picked = strategy.pickOneInRange(tower, range, List.of(firstFar, secondFar, near), false);

        assertEquals(1, picked.size());
        assertSame(firstFar, picked.get(0));
    }
}
