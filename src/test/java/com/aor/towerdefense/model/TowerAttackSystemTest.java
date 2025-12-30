package com.aor.towerdefense.model;

import com.aor.towerdefense.model.enemy.Enemy;
import com.aor.towerdefense.model.tower.Tower;
import com.aor.towerdefense.model.tower.TowerType;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TowerAttackSystemTest {

    @Test
    void delegatesUpdateToEachTower() {
        TowerAttackSystem sys = new TowerAttackSystem();
        CountingTower t1 = new CountingTower(new Position(1, 1));
        CountingTower t2 = new CountingTower(new Position(2, 2));

        sys.update(10, List.of(t1, t2), new ArrayList<>());

        assertEquals(1, t1.calls);
        assertEquals(1, t2.calls);
    }

    static class CountingTower extends Tower {
        int calls = 0;

        CountingTower(Position pos) {
            super(pos, TowerType.CLOSE_RANGE);
        }

        @Override
        public void update(long dtMs, List<Enemy> enemies) {
            calls++;
        }
    }
}
