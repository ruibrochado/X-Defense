package com.aor.towerdefense.controller;

import com.aor.towerdefense.model.GameSession;
import com.aor.towerdefense.model.Position;
import com.aor.towerdefense.model.map.MapModel;
import com.aor.towerdefense.model.map.MapNumber;
import com.aor.towerdefense.model.tower.Tower;
import com.aor.towerdefense.model.tower.TowerFactory;
import com.aor.towerdefense.model.tower.TowerType;
import com.aor.towerdefense.model.tower.upgrade.UpgradeType;
import com.aor.towerdefense.testutil.TestUtils;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class MapControllerTest {

    @Test
    void firstClickPreviewsSecondClickPlacesTower() throws IOException {
        MapModel map = new MapModel(MapNumber.MAP1);
        GameSession s = new GameSession(map, new TowerFactory(), 10000, 100);
        MapController c = new MapController(s);

        Position p = TestUtils.findBuildable(map);

        c.selectTower(TowerType.CLOSE_RANGE);
        assertEquals(TowerType.CLOSE_RANGE, c.getPlacingType());
        assertNull(c.getPreview());

        c.onMapClick(p, 1000);
        assertEquals(p, c.getPreview());
        assertEquals(TowerType.CLOSE_RANGE, c.getPlacingType());

        c.onMapClick(p, 1010);
        assertNull(c.getPreview());
        assertNull(c.getPlacingType());

        assertNotNull(s.getTowerAt(p));
    }

    @Test
    void invalidPlacementFlashesAndShowsMessage() throws IOException {
        MapModel map = new MapModel(MapNumber.MAP1);
        GameSession s = new GameSession(map, new TowerFactory(), 10000, 100);
        MapController c = new MapController(s);

        Position bad = TestUtils.findNonBuildable(map);

        long now = 2000;
        c.selectTower(TowerType.CLOSE_RANGE);
        c.onMapClick(bad, now);
        c.onMapClick(bad, now);

        assertTrue(c.isInvalidFlashActive(now));
        assertEquals("INVALID", c.getUiMessage(now));
    }

    @Test
    void noCoinsPlacementShowsNoCoinsMessage() throws IOException {
        MapModel map = new MapModel(MapNumber.MAP1);
        GameSession s = new GameSession(map, new TowerFactory(), 0, 100);
        MapController c = new MapController(s);

        Position p = TestUtils.findBuildable(map);

        long now = 3000;
        c.selectTower(TowerType.CLOSE_RANGE);
        c.onMapClick(p, now);
        c.onMapClick(p, now);

        assertEquals("NO COINS", c.getUiMessage(now));
        assertNull(s.getTowerAt(p));
    }

    @Test
    void selectingTowerAndUpgradingBetweenWaves() throws IOException {
        MapModel map = new MapModel(MapNumber.MAP1);
        GameSession s = new GameSession(map, new TowerFactory(), 10000, 100);
        MapController c = new MapController(s);

        Position p = TestUtils.findBuildable(map);
        assertTrue(s.placeTower(p, TowerType.CLOSE_RANGE));

        Tower t = s.getTowerAt(p);
        assertNotNull(t);

        s.startNextWave();
        assertTrue(s.getWaveManager().isWaveActive());

        long now = 10000;
        s.update(now);
        s.update(now + 20000);

        for (var e : s.getArena().getEnemiesSnapshot()) e.takeDamage(9999);
        s.update(now + 20001);

        assertTrue(s.isBetweenWaves());

        c.onMapClick(p, now + 20010);
        assertNotNull(c.getSelectedTower());
        assertTrue(c.shouldShowUpgrades());

        int coinsBefore = s.getCoins();
        int cost = t.getNextUpgradeCost(UpgradeType.DAMAGE);

        c.upgradeSelectedDamage(now + 20020);

        assertEquals(1, t.getDamageLevel());
        assertEquals(coinsBefore - cost, s.getCoins());
    }

    @Test
    void upgradeDeniedWhenNoCoinsShowsMessage() throws IOException {
        MapModel map = new MapModel(MapNumber.MAP1);
        GameSession s = new GameSession(map, new TowerFactory(), 10000, 100);
        MapController c = new MapController(s);

        Position p = TestUtils.findBuildable(map);
        assertTrue(s.placeTower(p, TowerType.CLOSE_RANGE));
        Tower t = s.getTowerAt(p);

        s.startNextWave();
        long now = 50000;
        s.update(now);
        s.update(now + 20000);
        for (var e : s.getArena().getEnemiesSnapshot()) e.takeDamage(9999);
        s.update(now + 20001);

        c.onMapClick(p, now + 20010);

        TestUtils.setPrivateInt(s, "coins", 0);

        c.upgradeSelectedDamage(now + 20020);

        assertEquals("NO COINS", c.getUiMessage(now + 20020));
        assertEquals(0, t.getDamageLevel());
    }

    @Test
    void shouldShowUpgradesFalseWhenTowerSelectedButNotBetweenWaves() {
        GameSession session = mock(GameSession.class);
        Tower tower = mock(Tower.class);

        when(session.getTowerAt(new Position(5, 5))).thenReturn(tower);
        when(session.isBetweenWaves()).thenReturn(false);

        MapController c = new MapController(session);

        c.onMapClick(new Position(5, 5), 1000);

        assertNotNull(c.getSelectedTower());
        assertFalse(c.shouldShowUpgrades());

        verify(session).getTowerAt(new Position(5, 5));
        verify(session).isBetweenWaves();
    }

    @Test
    void placementFailWhenCoinsEqualCostMustShowInvalidNotNoCoins() {
        GameSession session = mock(GameSession.class);
        MapController c = new MapController(session);

        Position p = new Position(3, 3);
        TowerType type = TowerType.CLOSE_RANGE;

        c.selectTower(type);

        long now = 1000;

        c.onMapClick(p, now);

        when(session.placeTower(p, type)).thenReturn(false);
        when(session.getCoins()).thenReturn(type.getCost());

        c.onMapClick(p, now);

        assertEquals("INVALID", c.getUiMessage(now));
    }

    @Test
    void invalidFlashIsFalseExactlyAtExpiration_andMessageIsNullExactlyAtExpiration() {
        GameSession session = mock(GameSession.class);
        MapController c = new MapController(session);

        Position p = new Position(4, 4);
        TowerType type = TowerType.CLOSE_RANGE;

        c.selectTower(type);

        long now = 2000;

        c.onMapClick(p, now);

        when(session.placeTower(p, type)).thenReturn(false);
        when(session.getCoins()).thenReturn(0);

        c.onMapClick(p, now);

        long flashEnd = now + 600;
        assertFalse(c.isInvalidFlashActive(flashEnd));

        long msgEnd = now + 1200;
        assertNull(c.getUiMessage(msgEnd));
    }

    @Test
    void invalidBlinkOnPatternMustAlternateBy120ms() {
        GameSession session = mock(GameSession.class);
        MapController c = new MapController(session);

        Position p = new Position(2, 2);
        TowerType type = TowerType.CLOSE_RANGE;

        c.selectTower(type);

        long now = 0;

        c.onMapClick(p, now);

        when(session.placeTower(p, type)).thenReturn(false);
        when(session.getCoins()).thenReturn(0);

        c.onMapClick(p, now);

        assertTrue(c.isInvalidBlinkOn(0));
        assertFalse(c.isInvalidBlinkOn(120));
        assertTrue(c.isInvalidBlinkOn(240));
        assertFalse(c.isInvalidBlinkOn(360));
    }

    @Test
    void upgradeAllowsWhenCostEqualsCoins_andNoCoinsPreventsCall() {
        GameSession session = mock(GameSession.class);
        Tower tower = mock(Tower.class);

        Position p = new Position(7, 7);

        when(session.getTowerAt(p)).thenReturn(tower);
        when(session.isBetweenWaves()).thenReturn(true);

        when(tower.canUpgrade(UpgradeType.DAMAGE)).thenReturn(true);
        when(tower.getNextUpgradeCost(UpgradeType.DAMAGE)).thenReturn(50);

        MapController c = new MapController(session);
        c.onMapClick(p, 10000);

        // cost == coins
        when(session.getCoins()).thenReturn(50);
        c.upgradeSelectedDamage(10010);
        verify(session).upgradeTower(tower, UpgradeType.DAMAGE);

        // cost > coins
        reset(session);
        when(session.getTowerAt(p)).thenReturn(tower);
        when(session.isBetweenWaves()).thenReturn(true);
        when(session.getCoins()).thenReturn(49);
        when(tower.canUpgrade(UpgradeType.DAMAGE)).thenReturn(true);
        when(tower.getNextUpgradeCost(UpgradeType.DAMAGE)).thenReturn(50);

        c.onMapClick(p, 10020);
        c.upgradeSelectedDamage(10020);

        verify(session, never()).upgradeTower(any(), any());
        assertEquals("NO COINS", c.getUiMessage(10020));
    }

    @Test
    void startWaveDelegatesToSession() {
        GameSession session = mock(GameSession.class);
        MapController c = new MapController(session);

        c.startWave();

        verify(session).startNextWave();
    }
}
