package com.aor.towerdefense.model;

import com.aor.towerdefense.model.enemy.Enemy;
import com.aor.towerdefense.model.enemy.EnemyType;
import com.aor.towerdefense.model.map.MapModel;
import com.aor.towerdefense.model.map.MapNumber;
import com.aor.towerdefense.model.map.route.strategy.PathStrategy;
import com.aor.towerdefense.model.tower.Tower;
import com.aor.towerdefense.model.tower.TowerFactory;
import com.aor.towerdefense.model.tower.TowerType;
import com.aor.towerdefense.model.tower.upgrade.UpgradeType;
import com.aor.towerdefense.testutil.TestUtils;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

import java.io.IOException;
import java.lang.reflect.Field;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.*;

class GameSessionTest {

    private static GameSession newSessionWithStubMap(int coins, int hp) {
        MapModel map = mock(MapModel.class);
        PathStrategy strategy = () -> List.of(new Position(1, 1), new Position(2, 1));

        when(map.getCurrentMap()).thenReturn(MapNumber.MAP1);
        when(map.getPathStrategy()).thenReturn(strategy);

        when(map.getWidth()).thenReturn(5);
        when(map.getHeight()).thenReturn(5);
        when(map.isBuildable(any(Position.class))).thenReturn(true);

        return new GameSession(map, new TowerFactory(), coins, hp);
    }

    private static void setField(Object target, String name, Object value) {
        try {
            Field f = target.getClass().getDeclaredField(name);
            f.setAccessible(true);
            f.set(target, value);
        } catch (Exception e) {
            throw new AssertionError("Failed setting field " + name, e);
        }
    }

    @Test
    void placeTowerConsumesCoinsAndPreventsOverlapAndBorders() throws IOException {
        MapModel map = new MapModel(MapNumber.MAP1);
        GameSession s = new GameSession(map, new TowerFactory(), 10000, 100);

        Position p = TestUtils.findBuildable(map);

        assertFalse(s.canPlaceTower(new Position(0, p.getY()), TowerType.CLOSE_RANGE));
        assertFalse(s.canPlaceTower(new Position(map.getWidth() - 1, p.getY()), TowerType.CLOSE_RANGE));

        int coins0 = s.getCoins();
        assertTrue(s.placeTower(p, TowerType.CLOSE_RANGE));
        assertEquals(coins0 - TowerType.CLOSE_RANGE.getCost(), s.getCoins());

        assertFalse(s.placeTower(p, TowerType.CLOSE_RANGE));
        assertNotNull(s.getTowerAt(p));
    }

    @Test
    void upgradeTowerOnlyBetweenWavesAndConsumesCoins() throws IOException {
        MapModel map = new MapModel(MapNumber.MAP1);
        GameSession s = new GameSession(map, new TowerFactory(), 10000, 100);

        Position p = TestUtils.findBuildable(map);
        assertTrue(s.placeTower(p, TowerType.CLOSE_RANGE));
        Tower t = s.getTowerAt(p);
        assertNotNull(t);

        int coinsBefore = s.getCoins();
        s.upgradeTower(t, UpgradeType.DAMAGE);
        assertEquals(0, t.getDamageLevel());
        assertEquals(coinsBefore, s.getCoins());

        // startNextWave agora é void
        s.startNextWave();

        long now = 1000;
        s.update(now);
        s.update(now + 20000);

        for (var e : s.getArena().getEnemiesSnapshot()) e.takeDamage(9999);
        s.update(now + 20001);

        assertTrue(s.isBetweenWaves());

        int cost = t.getNextUpgradeCost(UpgradeType.DAMAGE);
        int coins0 = s.getCoins();

        s.upgradeTower(t, UpgradeType.DAMAGE);
        assertEquals(1, t.getDamageLevel());
        assertEquals(coins0 - cost, s.getCoins());
    }

    @Test
    void gettersWaveTotalWavesAndBaseHpAreNotHardcodedZero() {
        GameSession s = newSessionWithStubMap(1000, 123);

        WaveManager wm = mock(WaveManager.class);
        when(wm.getCurrentWaveNumber()).thenReturn(2);
        when(wm.getTotalWaves()).thenReturn(7);
        when(wm.isWaveActive()).thenReturn(false);
        when(wm.hasNextWave()).thenReturn(true);

        setField(s, "waveManager", wm);

        assertEquals(2, s.getWave());
        assertEquals(7, s.getTotalWaves());
        assertEquals(123, s.getBaseHp());
    }

    @Test
    void canPlaceTowerRejectsBordersEvenIfMapSaysBuildable() {
        GameSession s = newSessionWithStubMap(10000, 100);

        assertFalse(s.canPlaceTower(new Position(0, 1), TowerType.CLOSE_RANGE));
        assertFalse(s.canPlaceTower(new Position(4, 1), TowerType.CLOSE_RANGE));
        assertFalse(s.canPlaceTower(new Position(1, 0), TowerType.CLOSE_RANGE));
        assertFalse(s.canPlaceTower(new Position(1, 4), TowerType.CLOSE_RANGE));

        assertTrue(s.canPlaceTower(new Position(1, 1), TowerType.CLOSE_RANGE));
    }

    @Test
    void updateMustCallMoveEnemiesMakingEnemyMoveObservable() {
        GameSession s = newSessionWithStubMap(0, 100);

        WaveManager wm = mock(WaveManager.class);
        when(wm.isWaveActive()).thenReturn(false);
        when(wm.hasNextWave()).thenReturn(true);
        doNothing().when(wm).update(anyLong());
        setField(s, "waveManager", wm);

        CountingEnemy e = new CountingEnemy();
        s.getArena().addEnemy(e);

        s.update(1000);
        s.update(1001);

        assertEquals(1, e.calls);
        assertEquals(new Position(2, 1), e.getPosition());
    }

    @Test
    void updateMustCallTowerAttackSystemSoEnemyTakesDamage() {
        GameSession s = newSessionWithStubMap(10000, 100);

        WaveManager wm = mock(WaveManager.class);
        when(wm.isWaveActive()).thenReturn(false);
        when(wm.hasNextWave()).thenReturn(true);
        doNothing().when(wm).update(anyLong());
        setField(s, "waveManager", wm);

        Position tp = new Position(2, 2);
        assertTrue(s.placeTower(tp, TowerType.CLOSE_RANGE));

        StationaryEnemy e = new StationaryEnemy(new Position(2, 2));
        int hp0 = e.getHealth();
        s.getArena().addEnemy(e);

        s.update(1000);
        s.update(1010);

        assertTrue(e.getHealth() < hp0);
    }

    @Test
    void baseDestroyedAndVictoryLogicMustBeExact() {
        GameSession s = newSessionWithStubMap(0, 1);

        WaveManager wm = mock(WaveManager.class);
        doNothing().when(wm).update(anyLong());
        when(wm.isWaveActive()).thenReturn(false);
        when(wm.hasNextWave()).thenReturn(false);
        setField(s, "waveManager", wm);

        s.update(1000);
        FrameResult r1 = s.update(1001);

        assertFalse(r1.baseDestroyed());
        assertTrue(r1.victory());

        setField(s, "baseHp", 0);

        FrameResult r2 = s.update(1002);
        assertTrue(r2.baseDestroyed());
        assertFalse(r2.victory());
    }

    @Test
    void dtPassedToWaveManagerMustBeNowMinusLastUpdate() {
        GameSession s = newSessionWithStubMap(0, 100);

        WaveManager wm = mock(WaveManager.class);
        when(wm.isWaveActive()).thenReturn(false);
        when(wm.hasNextWave()).thenReturn(true);
        setField(s, "waveManager", wm);

        s.update(1000);
        s.update(1010);

        ArgumentCaptor<Long> cap = ArgumentCaptor.forClass(Long.class);
        verify(wm, atLeastOnce()).update(cap.capture());
        assertEquals(10L, cap.getValue());
    }

    @Test
    void startNextWaveDelegatesToWaveManager() {
        GameSession s = newSessionWithStubMap(0, 100);

        WaveManager wm = mock(WaveManager.class);
        doNothing().when(wm).startNextWave();
        setField(s, "waveManager", wm);

        s.startNextWave();
        s.startNextWave();

        verify(wm, times(2)).startNextWave();
    }

    static class CountingEnemy extends Enemy {
        int calls = 0;

        CountingEnemy() {
            super(EnemyType.RED, List.of(new Position(1, 1), new Position(2, 1)));
        }

        @Override
        public void move(long nowMs) {
            calls++;
            super.move(nowMs);
        }
    }

    static class StationaryEnemy extends Enemy {
        StationaryEnemy(Position p) {
            super(EnemyType.GREEN, List.of(p, new Position(p.getX() + 1, p.getY())));
        }

        @Override
        public void move(long nowMs) {
        }
    }
}
