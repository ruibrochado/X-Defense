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
        GameSession s = new GameSession(map, new TowerFactory(), 10_000, 100);
        MapController c = new MapController(s);

        Position p = TestUtils.findBuildable(map);

        c.selectTower(TowerType.CLOSE_RANGE);
        assertEquals(TowerType.CLOSE_RANGE, c.getPlacingType());
        assertNull(c.getPreview());

        c.onMapClick(p, 1_000);
        assertEquals(p, c.getPreview());
        assertEquals(TowerType.CLOSE_RANGE, c.getPlacingType());

        c.onMapClick(p, 1_010);
        assertNull(c.getPreview());
        assertNull(c.getPlacingType());

        assertNotNull(s.getTowerAt(p));
    }

    @Test
    void invalidPlacementFlashesAndShowsMessage() throws IOException {
        MapModel map = new MapModel(MapNumber.MAP1);
        GameSession s = new GameSession(map, new TowerFactory(), 10_000, 100);
        MapController c = new MapController(s);

        Position bad = TestUtils.findNonBuildable(map);

        long now = 2_000;
        c.selectTower(TowerType.CLOSE_RANGE);
        c.onMapClick(bad, now);
        c.onMapClick(bad, now);

        assertTrue(c.isInvalidFlashActive(now));
        assertNotNull(c.getUiMessage(now));
        assertEquals("INVALID", c.getUiMessage(now));
    }

    @Test
    void noCoinsPlacementShowsNoCoinsMessage() throws IOException {
        MapModel map = new MapModel(MapNumber.MAP1);
        GameSession s = new GameSession(map, new TowerFactory(), 0, 100);
        MapController c = new MapController(s);

        Position p = TestUtils.findBuildable(map);

        long now = 3_000;
        c.selectTower(TowerType.CLOSE_RANGE);
        c.onMapClick(p, now);
        c.onMapClick(p, now);

        assertEquals("NO COINS", c.getUiMessage(now));
        assertNull(s.getTowerAt(p));
    }

    @Test
    void selectingTowerAndUpgradingBetweenWaves() throws IOException {
        MapModel map = new MapModel(MapNumber.MAP1);
        GameSession s = new GameSession(map, new TowerFactory(), 10_000, 100);
        MapController c = new MapController(s);

        Position p = TestUtils.findBuildable(map);
        assertTrue(s.placeTower(p, TowerType.CLOSE_RANGE));

        Tower t = s.getTowerAt(p);
        assertNotNull(t);

        assertTrue(s.startNextWave());

        long now = 10_000;
        s.update(now);
        s.update(now + 20_000);

        for (var e : s.getArena().getEnemiesSnapshot()) e.takeDamage(9999);
        s.update(now + 20_001);

        assertTrue(s.isBetweenWaves());

        c.onMapClick(p, now + 20_010);
        assertNotNull(c.getSelectedTower());
        assertTrue(c.shouldShowUpgrades());

        int coinsBefore = s.getCoins();
        int cost = t.getNextUpgradeCost(UpgradeType.DAMAGE);

        assertTrue(c.upgradeSelectedDamage(now + 20_020));
        assertEquals(1, t.getDamageLevel());
        assertEquals(coinsBefore - cost, s.getCoins());
    }

    @Test
    void upgradeDeniedWhenNoCoinsShowsMessage() throws IOException {
        MapModel map = new MapModel(MapNumber.MAP1);
        GameSession s = new GameSession(map, new TowerFactory(), 10_000, 100);
        MapController c = new MapController(s);

        Position p = TestUtils.findBuildable(map);
        assertTrue(s.placeTower(p, TowerType.CLOSE_RANGE));
        Tower t = s.getTowerAt(p);

        assertTrue(s.startNextWave());
        long now = 50_000;
        s.update(now);
        s.update(now + 20_000);
        for (var e : s.getArena().getEnemiesSnapshot()) e.takeDamage(9999);
        s.update(now + 20_001);

        c.onMapClick(p, now + 20_010);

        TestUtils.setPrivateInt(s, "coins", 0);

        assertFalse(c.upgradeSelectedDamage(now + 20_020));
        assertEquals("NO COINS", c.getUiMessage(now + 20_020));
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

        // 1º clique: preview
        c.onMapClick(p, now);

        // 2º clique: tenta colocar mas falha
        when(session.placeTower(p, type)).thenReturn(false);
        when(session.getCoins()).thenReturn(type.getCost()); // coins == cost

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
        when(session.getCoins()).thenReturn(0); // força NO COINS para também cobrir mensagem

        c.onMapClick(p, now);

        // INVALID_FLASH_DURATION_MS = 600 no código
        long flashEnd = now + 600;
        assertFalse(c.isInvalidFlashActive(flashEnd));

        // UI_MESSAGE_DURATION_MS = 1200 no código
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

        // Dentro do flash (0..599)
        assertTrue(c.isInvalidBlinkOn(0));
        assertFalse(c.isInvalidBlinkOn(120));
        assertTrue(c.isInvalidBlinkOn(240));
        assertFalse(c.isInvalidBlinkOn(360));
    }

    @Test
    void upgradeAllowsWhenCostEqualsCoins_andReturnMustMatchSessionResult() {
        GameSession session = mock(GameSession.class);
        Tower tower = mock(Tower.class);

        Position p = new Position(7, 7);

        when(session.getTowerAt(p)).thenReturn(tower);
        when(session.isBetweenWaves()).thenReturn(true);

        when(tower.canUpgrade(UpgradeType.DAMAGE)).thenReturn(true);
        when(tower.getNextUpgradeCost(UpgradeType.DAMAGE)).thenReturn(50);

        when(session.getCoins()).thenReturn(50);

        MapController c = new MapController(session);
        c.onMapClick(p, 10_000);

        when(session.upgradeTower(tower, UpgradeType.DAMAGE)).thenReturn(true);
        assertTrue(c.upgradeSelectedDamage(10_010));

        when(session.upgradeTower(tower, UpgradeType.DAMAGE)).thenReturn(false);
        assertFalse(c.upgradeSelectedDamage(10_020));
    }

    @Test
    void startWaveReturnIsDelegated() {
        GameSession session = mock(GameSession.class);
        when(session.startNextWave()).thenReturn(false);

        MapController c = new MapController(session);

        assertFalse(c.startWave());
        verify(session).startNextWave();
    }
}
