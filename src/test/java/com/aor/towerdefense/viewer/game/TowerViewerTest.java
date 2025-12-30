package com.aor.towerdefense.viewer.menu;

import com.aor.towerdefense.gui.GUI;
import com.aor.towerdefense.model.Position;
import com.aor.towerdefense.model.tower.Tower;
import com.aor.towerdefense.model.tower.TowerFactory;
import com.aor.towerdefense.model.tower.TowerType;
import com.aor.towerdefense.viewer.Color;
import com.aor.towerdefense.viewer.game.TowerViewer;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;

public class TowerViewerTest {

    @Test
    public void drawCloseRangeDrawsCWithGreen() {
        GUI gui = mock(GUI.class);
        TowerViewer viewer = new TowerViewer();

        Tower tower = new TowerFactory().create(TowerType.CLOSE_RANGE, new Position(10, 5));

        viewer.draw(gui, tower);

        verify(gui, times(1)).drawChar(eq(new Position(10, 5)), eq('C'), eq(Color.GREEN));
        verifyNoMoreInteractions(gui);
    }

    @Test
    public void drawLongRangeDrawsLWithWhite() {
        GUI gui = mock(GUI.class);
        TowerViewer viewer = new TowerViewer();

        Tower tower = new TowerFactory().create(TowerType.LONG_RANGE, new Position(10, 5));

        viewer.draw(gui, tower);

        verify(gui, times(1)).drawChar(eq(new Position(10, 5)), eq('L'), eq(Color.WHITE));
        verifyNoMoreInteractions(gui);
    }

    @Test
    public void drawAoeDrawsAWithCyan() {
        GUI gui = mock(GUI.class);
        TowerViewer viewer = new TowerViewer();

        Tower tower = new TowerFactory().create(TowerType.AOE, new Position(10, 5));

        viewer.draw(gui, tower);

        verify(gui, times(1)).drawChar(eq(new Position(10, 5)), eq('A'), eq(Color.CYAN));
        verifyNoMoreInteractions(gui);
    }
}
