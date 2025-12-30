package com.aor.towerdefense.states;

import com.aor.towerdefense.audio.AudioService;
import com.aor.towerdefense.controller.MapController;
import com.aor.towerdefense.gui.GUI;
import com.aor.towerdefense.gui.widgets.Button;
import com.aor.towerdefense.model.FrameResult;
import com.aor.towerdefense.model.GameSession;
import com.aor.towerdefense.model.Position;
import com.aor.towerdefense.model.enemy.Enemy;
import com.aor.towerdefense.model.map.MapNumber;
import com.aor.towerdefense.model.tower.Tower;
import com.aor.towerdefense.model.tower.upgrade.UpgradeType;
import com.aor.towerdefense.states.menu.PauseMenuState;
import com.aor.towerdefense.testutil.FakeGUI;
import com.aor.towerdefense.testutil.StubAudioService;
import com.aor.towerdefense.testutil.TestUtils;
import com.aor.towerdefense.viewer.Color;
import com.aor.towerdefense.viewer.game.TowerViewer;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.RecordComponent;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

public class MapStateTest {

    private GUI gui;
    private Navigator navigator;
    private AudioService audio;

    private static GameSession sessionOf(MapState s) {
        return (GameSession) TestUtils.getPrivate(s, "session");
    }

    private static Button startBtnOf(MapState s) {
        return (Button) TestUtils.getPrivate(s, "startBtn");
    }

    private static Button dmgBtnOf(MapState s) {
        return (Button) TestUtils.getPrivate(s, "dmgUpgradeBtn");
    }

    private static Button spdBtnOf(MapState s) {
        return (Button) TestUtils.getPrivate(s, "spdUpgradeBtn");
    }

    private static MapController controllerOf(MapState s) {
        return (MapController) TestUtils.getPrivate(s, "controller");
    }

    private static void setPrivate(Object target, String fieldName, Object value) {
        Class<?> c = target.getClass();
        while (c != null) {
            try {
                Field f = c.getDeclaredField(fieldName);
                f.setAccessible(true);
                f.set(target, value);
                return;
            } catch (NoSuchFieldException ignored) {
                c = c.getSuperclass();
            } catch (IllegalAccessException e) {
                throw new AssertionError("Failed to set field: " + fieldName, e);
            }
        }
        throw new AssertionError("Field not found: " + fieldName);
    }

    private static FrameResult frameResult(boolean baseDestroyed, boolean victory) {
        try {
            for (Constructor<?> ctor : FrameResult.class.getDeclaredConstructors()) {
                Class<?>[] p = ctor.getParameterTypes();
                if (p.length == 2 && p[0] == boolean.class && p[1] == boolean.class) {
                    ctor.setAccessible(true);
                    return (FrameResult) ctor.newInstance(baseDestroyed, victory);
                }
            }

            if (FrameResult.class.isRecord()) {
                RecordComponent[] rc = FrameResult.class.getRecordComponents();
                Class<?>[] types = Arrays.stream(rc).map(RecordComponent::getType).toArray(Class[]::new);
                Object[] args = new Object[rc.length];

                for (int i = 0; i < rc.length; i++) {
                    String name = rc[i].getName();
                    Class<?> t = rc[i].getType();

                    if (t == boolean.class) {
                        if ("baseDestroyed".equals(name)) args[i] = baseDestroyed;
                        else if ("victory".equals(name)) args[i] = victory;
                        else args[i] = false;
                    } else if (t == int.class) args[i] = 0;
                    else if (t == long.class) args[i] = 0L;
                    else if (t == double.class) args[i] = 0.0;
                    else args[i] = null;
                }

                Constructor<FrameResult> ctor = FrameResult.class.getDeclaredConstructor(types);
                ctor.setAccessible(true);
                return ctor.newInstance(args);
            }

            throw new IllegalStateException("No usable constructor found for FrameResult");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    private static void clearGui(FakeGUI gui) {
        gui.drawPixels.clear();
        gui.drawTexts.clear();
        gui.drawChars.clear();
        gui.drawButtons.clear();
        gui.drawRects.clear();
    }

    private static void killAllEnemies(GameSession session) {
        for (Enemy e : session.getArena().getEnemiesSnapshot()) {
            e.takeDamage(9999);
        }
    }

    private static long spawnAllAndFinishWave(MapState state, long t) {
        GameSession session = sessionOf(state);

        long tSpawn = t + 100000;
        state.step(tSpawn);

        killAllEnemies(session);

        long tCleanup = tSpawn + 1;
        state.step(tCleanup);
        return tCleanup;
    }

    private static boolean hasDrawText(FakeGUI gui, Position pos, String text) {
        return gui.drawTexts.stream().anyMatch(c -> c.pos().equals(pos) && c.text().equals(text));
    }

    private static boolean hasOverlayBg(FakeGUI gui, Color bg) {
        return gui.drawTexts.stream().anyMatch(c -> " ".equals(c.text()) && c.bg() == bg);
    }

    private static boolean hasButtonText(FakeGUI gui, String text) {
        return gui.drawButtons.stream().anyMatch(b -> text.equals(b.text()));
    }

    private static boolean hasDrawChar(FakeGUI gui, Position pos) {
        return gui.drawChars.stream().anyMatch(call -> {
            try {
                Object p = tryGet(call, "pos", "getPos");
                Character c = (Character) tryGet(call, "ch", "getCh", "c", "getC", "character", "getCharacter");

                if (!(p instanceof Position)) return false;
                if (c == null) return false;

                return p.equals(pos) && c == 'X';
            } catch (Exception e) {
                return false;
            }
        });
    }

    private static Object tryGet(Object target, String... names) {
        Class<?> c = target.getClass();

        for (String n : names) {
            try {
                var m = c.getMethod(n);
                m.setAccessible(true);
                return m.invoke(target);
            } catch (Exception ignored) {
            }
        }

        for (String n : names) {
            try {
                var f = c.getDeclaredField(n);
                f.setAccessible(true);
                return f.get(target);
            } catch (Exception ignored) {
            }
        }

        return null;
    }

    @BeforeEach
    void setUp() {
        gui = mock(GUI.class);
        navigator = mock(Navigator.class);
        audio = mock(AudioService.class);
    }

    @Test
    void renderCallsClearRefreshAndDrawsButtons() throws IOException {
        MapState state = new MapState(gui, navigator, MapNumber.MAP1, audio);

        state.render();

        verify(gui, times(1)).clear();

        verify(gui).drawButton(any(Position.class), eq("CLOSE-RANGE"), anyBoolean(), any(Color.class), any(Color.class));
        verify(gui).drawButton(any(Position.class), eq("LONG-RANGE "), anyBoolean(), any(Color.class), any(Color.class));
        verify(gui).drawButton(any(Position.class), eq("    AOE    "), anyBoolean(), any(Color.class), any(Color.class));
        verify(gui).drawButton(any(Position.class), eq("START"), anyBoolean(), any(Color.class), any(Color.class));

        verify(gui, times(1)).refresh();
    }

    @Test
    void pauseActionPushesPauseMenuState() throws IOException {
        MapState state = new MapState(gui, navigator, MapNumber.MAP1, audio);

        state.keyPressed(GUI.ACTION.PAUSE);

        verify(navigator, times(1)).pushState(isA(PauseMenuState.class));
    }

    @Test
    void stepWhenBaseDestroyedChangesToGameOverMenuState() throws IOException {
        MapState state = new MapState(gui, navigator, MapNumber.MAP1, audio);

        GameSession sessionMock = mock(GameSession.class);
        when(sessionMock.update(anyLong())).thenReturn(frameResult(true, false));
        setPrivate(state, "session", sessionMock);

        state.step(2000);

        verify(navigator, times(1)).changeState(isA(com.aor.towerdefense.states.menu.GameOverMenuState.class));
        verify(navigator, never()).onLevelWon(any());
    }

    @Test
    void stepWhenVictoryCallsNavigatorOnLevelWon() throws IOException {
        MapState state = new MapState(gui, navigator, MapNumber.MAP1, audio);

        GameSession sessionMock = mock(GameSession.class);
        when(sessionMock.update(anyLong())).thenReturn(frameResult(false, true));
        setPrivate(state, "session", sessionMock);

        state.step(2000);

        verify(navigator, times(1)).onLevelWon(eq(MapNumber.MAP1));
    }

    @Test
    void upgradeButtonsAreHiddenImmediatelyAfterConstruction() throws IOException {
        FakeGUI fg = new FakeGUI(90, 35);
        AudioService stubAudio = new StubAudioService(50);

        MapState state = new MapState(fg, navigator, MapNumber.MAP1, stubAudio);

        fg.drawButtons.clear();
        state.render();

        assertFalse(fg.drawButtons.stream().anyMatch(b -> b.text().startsWith("DAMAGE +")));
        assertFalse(fg.drawButtons.stream().anyMatch(b -> b.text().startsWith("ATK SPD +")));
    }

    @Test
    void onMouseClickAtX0InsideMapInvokesControllerOnMapClick() throws IOException {
        FakeGUI fg = new FakeGUI(90, 35);
        AudioService stubAudio = new StubAudioService(50);
        MapState state = new MapState(fg, navigator, MapNumber.MAP1, stubAudio);

        MapController controllerMock = mock(MapController.class);
        setPrivate(state, "controller", controllerMock);

        state.onMouseClick(new Position(0, 0));

        verify(controllerMock, times(1)).onMapClick(eq(new Position(0, 0)), anyLong());
    }

    @Test
    void onMouseClickAtBottomRowInvokesControllerOnMapClickButYEqualsMapHDoesNot() throws IOException {
        FakeGUI fg = new FakeGUI(90, 35);
        AudioService stubAudio = new StubAudioService(50);
        MapState state = new MapState(fg, navigator, MapNumber.MAP1, stubAudio);

        int mapH = sessionOf(state).getMap().getHeight();

        MapController controllerMock = mock(MapController.class);
        setPrivate(state, "controller", controllerMock);

        Position inside = new Position(0, mapH - 1);
        state.onMouseClick(inside);
        verify(controllerMock, times(1)).onMapClick(eq(inside), anyLong());

        reset(controllerMock);

        Position outside = new Position(0, mapH);
        state.onMouseClick(outside);
        verify(controllerMock, never()).onMapClick(any(Position.class), anyLong());
    }

    @Test
    void renderDrawsMapInsideMapAreaAndHudWaveText() throws IOException {
        FakeGUI fg = new FakeGUI(90, 35);
        AudioService stubAudio = new StubAudioService(50);
        MapState state = new MapState(fg, navigator, MapNumber.MAP1, stubAudio);

        state.step(1000);
        state.render();

        int mapW = sessionOf(state).getMap().getWidth();
        int mapH = sessionOf(state).getMap().getHeight();

        assertTrue(fg.drawPixels.stream().anyMatch(p ->
                p.pos().getX() >= 0 && p.pos().getX() < mapW &&
                        p.pos().getY() >= 0 && p.pos().getY() < mapH
        ));

        assertTrue(hasDrawText(fg, new Position(75, 1), "WAVE"));
    }

    @Test
    void placingTowerShowsOverlayWithCorrectBlinkColorAndCancelTextAndXFlash() throws IOException {
        FakeGUI fg = new FakeGUI(90, 35);
        AudioService stubAudio = new StubAudioService(50);
        MapState state = new MapState(fg, navigator, MapNumber.MAP1, stubAudio);

        GameSession session = sessionOf(state);

        long now = 1000;
        state.step(now);

        state.onMouseClick(new Position(75, 7));

        Position bad = TestUtils.findNonBuildable(session.getMap());
        state.onMouseClick(bad);
        state.onMouseClick(bad);

        clearGui(fg);
        state.render();

        MapController c = controllerOf(state);
        Color expectedOverlay = c.isInvalidBlinkOn(now) ? Color.RED : Color.GREY;
        assertTrue(hasOverlayBg(fg, expectedOverlay));

        assertTrue(hasDrawText(fg, new Position(76, 20), "PRESS  X  TO"));
        assertTrue(hasDrawText(fg, new Position(76, 22), "CANCEL TOWER"));

        assertTrue(fg.drawTexts.stream().anyMatch(t ->
                t.pos().equals(new Position(78, 30)) &&
                        t.fg() == Color.RED &&
                        t.bg() == Color.BLACK &&
                        t.text() != null &&
                        !t.text().isBlank()
        ));

        assertTrue(hasDrawChar(fg, bad));
    }

    @Test
    void betweenWavesWithNoSelectedTowerShowsUpgradeHintTexts() throws IOException {
        FakeGUI fg = new FakeGUI(90, 35);
        AudioService stubAudio = new StubAudioService(50);
        MapState state = new MapState(fg, navigator, MapNumber.MAP1, stubAudio);

        GameSession session = sessionOf(state);

        long t = 1000;
        state.step(t);

        // Click "Start WAVE"
        state.onMouseClick(new Position(78, 33));

        t = spawnAllAndFinishWave(state, t);

        assertTrue(session.isBetweenWaves());
        assertNull(controllerOf(state).getSelectedTower());

        clearGui(fg);
        state.render();

        assertTrue(hasDrawText(fg, new Position(75, 21), " CLICK IN ANY"));
        assertTrue(hasDrawText(fg, new Position(74, 23), "TOWER TO UPGRADE"));
    }


    @Test
    void renderCallsTowerViewerDrawWhenThereIsAtLeastOneTower() throws IOException {
        FakeGUI fg = new FakeGUI(90, 35);
        AudioService stubAudio = new StubAudioService(50);
        MapState state = new MapState(fg, navigator, MapNumber.MAP1, stubAudio);

        GameSession session = sessionOf(state);

        Position buildable = TestUtils.findBuildable(session.getMap());

        state.step(1000);
        state.onMouseClick(new Position(75, 7));
        state.onMouseClick(buildable);
        state.onMouseClick(buildable);

        assertFalse(session.getTowersSnapshot().isEmpty());

        TowerViewer tvMock = mock(TowerViewer.class);
        setPrivate(state, "towerViewer", tvMock);

        clearGui(fg);
        state.render();

        verify(tvMock, atLeastOnce()).draw(eq(fg), any(Tower.class));
    }

    @Test
    void upgradeButtonsBecomeVisibleAndShowCorrectTextsWhenUpgradeIsPossible() throws IOException {
        FakeGUI fg = new FakeGUI(90, 35);
        AudioService stubAudio = new StubAudioService(50);
        MapState state = new MapState(fg, navigator, MapNumber.MAP1, stubAudio);

        MapController controllerMock = mock(MapController.class);
        Tower towerMock = mock(Tower.class);

        when(controllerMock.getPlacingType()).thenReturn(null);
        when(controllerMock.getPreview()).thenReturn(null);
        when(controllerMock.getUiMessage(anyLong())).thenReturn(null);
        when(controllerMock.shouldShowUpgrades()).thenReturn(true);
        when(controllerMock.getSelectedTower()).thenReturn(towerMock);

        when(towerMock.canUpgrade(UpgradeType.DAMAGE)).thenReturn(true);
        when(towerMock.canUpgrade(UpgradeType.ATTACK_SPEED)).thenReturn(true);
        when(towerMock.getNextUpgradeCost(UpgradeType.DAMAGE)).thenReturn(7);
        when(towerMock.getNextUpgradeCost(UpgradeType.ATTACK_SPEED)).thenReturn(9);

        setPrivate(state, "controller", controllerMock);

        dmgBtnOf(state).setVisible(false);
        spdBtnOf(state).setVisible(false);
        dmgBtnOf(state).setEnabled(false);
        spdBtnOf(state).setEnabled(false);

        clearGui(fg);
        state.step(1_000);
        state.render();

        assertTrue(hasButtonText(fg, "DAMAGE + (7)"));
        assertTrue(hasButtonText(fg, "ATK SPD + (9)"));
    }

    @Test
    void clickingUpgradeButtonsDelegatesToControllerActions() throws IOException {
        FakeGUI fg = new FakeGUI(90, 35);
        AudioService stubAudio = new StubAudioService(50);
        MapState state = new MapState(fg, navigator, MapNumber.MAP1, stubAudio);

        MapController controllerMock = mock(MapController.class);
        Tower towerMock = mock(Tower.class);

        when(controllerMock.getPlacingType()).thenReturn(null);
        when(controllerMock.getPreview()).thenReturn(null);
        when(controllerMock.getUiMessage(anyLong())).thenReturn(null);
        when(controllerMock.shouldShowUpgrades()).thenReturn(true);
        when(controllerMock.getSelectedTower()).thenReturn(towerMock);

        when(towerMock.canUpgrade(UpgradeType.DAMAGE)).thenReturn(true);
        when(towerMock.canUpgrade(UpgradeType.ATTACK_SPEED)).thenReturn(true);
        when(towerMock.getNextUpgradeCost(UpgradeType.DAMAGE)).thenReturn(7);
        when(towerMock.getNextUpgradeCost(UpgradeType.ATTACK_SPEED)).thenReturn(9);

        setPrivate(state, "controller", controllerMock);

        long now = 2_000;
        clearGui(fg);
        state.step(now);
        state.render();

        state.onMouseClick(new Position(75, 22));
        state.onMouseClick(new Position(75, 24));

        verify(controllerMock).upgradeSelectedDamage(eq(now));
        verify(controllerMock).upgradeSelectedAttackSpeed(eq(now));
    }

    @Test
    void clickingCloseRangeTowerButtonPrintsPlacementHint() throws IOException {
        FakeGUI fg = new FakeGUI(90, 35);
        AudioService stubAudio = new StubAudioService(50);
        MapState state = new MapState(fg, navigator, MapNumber.MAP1, stubAudio);

        PrintStream oldOut = System.out;
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        System.setOut(new PrintStream(baos));
        try {
            state.onMouseClick(new Position(75, 7));
        } finally {
            System.setOut(oldOut);
        }

        String out = baos.toString();
        assertTrue(out.contains("Modo de colocação"));
        assertTrue(out.contains("Close-range"));
    }

    @Test
    void startButtonResetsToStartIsDrawnAndIsNotClickableAfterLastWave() throws IOException {
        FakeGUI fg = new FakeGUI(90, 35);
        AudioService stubAudio = new StubAudioService(50);
        MapState state = new MapState(fg, navigator, MapNumber.MAP1, stubAudio);

        GameSession session = sessionOf(state);

        long t = 1000;
        state.step(t);

        int total = session.getWaveManager().getTotalWaves();
        for (int i = 0; i < total; i++) {
            state.onMouseClick(new Position(78, 33));
            assertTrue(session.getWaveManager().isWaveActive());
            t = spawnAllAndFinishWave(state, t);
        }

        assertFalse(session.getWaveManager().canStartNextWave());

        Button start = startBtnOf(state);
        start.setText("RUNNING");
        start.setEnabled(true);
        start.setVisible(false);

        MapController controllerMock = mock(MapController.class);
        setPrivate(state, "controller", controllerMock);

        clearGui(fg);
        state.render();

        assertTrue(hasButtonText(fg, "START"));

        state.onMouseClick(new Position(78, 33));
        verify(controllerMock, never()).startWave();
    }

    @Test
    void pausePushUsesNavigatorWithConcreteStateInstance() throws IOException {
        MapState state = new MapState(gui, navigator, MapNumber.MAP1, audio);

        state.keyPressed(GUI.ACTION.PAUSE);

        ArgumentCaptor<GameState> captor = ArgumentCaptor.forClass(GameState.class);
        verify(navigator).pushState(captor.capture());
        assertTrue(captor.getValue() instanceof PauseMenuState);
    }
}
