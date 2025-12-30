package com.aor.towerdefense.model.tower;

import com.aor.towerdefense.model.Position;
import com.aor.towerdefense.model.enemy.Enemy;
import com.aor.towerdefense.model.enemy.EnemyType;
import com.aor.towerdefense.model.tower.upgrade.UpgradeType;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class TowerBehaviorTest {

    @Test
    void towerAttacksThenRespectsCooldownThenAttacksAgain() {
        Tower t = new TowerFactory().create(TowerType.CLOSE_RANGE, new Position(10, 10));
        Enemy in = new Enemy(EnemyType.GREEN, List.of(new Position(11, 10)));

        int hp0 = in.getHealth();

        t.update(0, List.of(in));      // attack
        int hp1 = in.getHealth();
        assertTrue(hp1 < hp0);

        t.update(100, List.of(in));    // cooldown
        int hp2 = in.getHealth();
        assertEquals(hp1, hp2);

        t.update(500, List.of(in));    // end cooldown
        int hp3 = in.getHealth();
        assertTrue(hp3 < hp2);
    }

    @Test
    void upgradesStopAtMaxAndCostBecomesMinusOneWhenMaxed() {
        Tower t = new TowerFactory().create(TowerType.LONG_RANGE, new Position(5, 5));

        int max = t.getType().getUpgrades().maxLevel();

        for (int i = 0; i < max; i++) {
            assertTrue(t.applyUpgrade(UpgradeType.DAMAGE));
        }
        assertFalse(t.canUpgrade(UpgradeType.DAMAGE));
        assertFalse(t.applyUpgrade(UpgradeType.DAMAGE));
        assertEquals(-1, t.getNextUpgradeCost(UpgradeType.DAMAGE));
    }

    @Test
    void baseDamageMustMatchEnumConstants() {
        assertEquals(6, TowerType.CLOSE_RANGE.getBaseDamage());
        assertEquals(4, TowerType.LONG_RANGE.getBaseDamage());
        assertEquals(2, TowerType.AOE.getBaseDamage());
    }
}
