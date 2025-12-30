package com.aor.towerdefense.model;

import com.aor.towerdefense.model.enemy.Enemy;
import com.aor.towerdefense.model.map.MapNumber;
import com.aor.towerdefense.model.map.route.strategy.PathStrategy;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class WaveManagerTest {

    @Test
    void startsWaveAndSpawnsEnemiesOverTime() {
        Arena arena = new Arena();
        PathStrategy strategy = () -> List.of(new Position(1, 1), new Position(2, 1));
        WaveManager wm = new WaveManager(arena, MapNumber.MAP1, strategy);

        assertEquals(0, wm.getCurrentWaveNumber());
        assertTrue(wm.canStartNextWave());

        wm.startNextWave();

        assertFalse(wm.canStartNextWave());
        assertEquals(1, wm.getCurrentWaveNumber());
        assertTrue(wm.isWaveActive());

        wm.update(0);
        assertEquals(1, arena.getEnemiesSnapshot().size());

        wm.update(900L * 9);
        assertEquals(10, arena.getEnemiesSnapshot().size());

        for (Enemy e : arena.getEnemiesSnapshot()) e.takeDamage(9999);
        arena.cleanupAndComputeFrameResult();

        assertFalse(wm.isWaveActive());
        assertTrue(wm.canStartNextWave());
    }

    @Test
    void startNextWaveRejectsWhenAlreadyActive() {
        Arena arena = new Arena();
        PathStrategy strategy = () -> List.of(new Position(1, 1));
        WaveManager wm = new WaveManager(arena, MapNumber.MAP1, strategy);

        assertTrue(wm.canStartNextWave());

        wm.startNextWave();
        int waveAfterFirstStart = wm.getCurrentWaveNumber();
        assertEquals(1, waveAfterFirstStart);
        assertFalse(wm.canStartNextWave());
        assertTrue(wm.isWaveActive());

        wm.startNextWave();
        assertEquals(waveAfterFirstStart, wm.getCurrentWaveNumber());
    }
}
