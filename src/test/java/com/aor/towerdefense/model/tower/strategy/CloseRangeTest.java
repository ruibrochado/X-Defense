package com.aor.towerdefense.model.tower.strategy;

import com.aor.towerdefense.model.Position;
import com.aor.towerdefense.model.enemy.Enemy;
import com.aor.towerdefense.model.enemy.EnemyType;
import com.aor.towerdefense.model.tower.Tower;
import com.aor.towerdefense.model.tower.TowerFactory;
import com.aor.towerdefense.model.tower.TowerType;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class CloseRangeTest {

    @Test
    void closeRangeTowerDamagesEnemyInRange() {
        Tower t = new TowerFactory().create(TowerType.CLOSE_RANGE, new Position(10, 10));

        Enemy in = new Enemy(EnemyType.GREEN, List.of(new Position(11, 10)));
        Enemy out = new Enemy(EnemyType.GREEN, List.of(new Position(20, 20)));

        int hpIn = in.getHealth();
        int hpOut = out.getHealth();

        t.update(1000L, List.of(in, out));

        assertTrue(in.getHealth() < hpIn);
        assertEquals(hpOut, out.getHealth());
    }
}
