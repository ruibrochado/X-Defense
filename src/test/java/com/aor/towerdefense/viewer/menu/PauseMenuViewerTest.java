package com.aor.towerdefense.viewer.menu;

import com.aor.towerdefense.gui.GUI;
import com.aor.towerdefense.model.Position;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

public class PauseMenuViewerTest {

    @Test
    void getCurrentMapReturnsCurrentMenuAndUpdatesOnSetMenu() throws IOException {
        PauseMenuViewer viewer = new PauseMenuViewer(MenuImages.PAUSE, new Position(0, 0));

        assertEquals(MenuImages.PAUSE, viewer.getCurrentMap());

        viewer.setMenu(MenuImages.OPTIONS);
        assertEquals(MenuImages.OPTIONS, viewer.getCurrentMap());
    }

    @Test
    public void drawDelegatesToSpriteViewerWithoutClearingOrRefreshing() throws IOException {
        GUI gui = mock(GUI.class);

        PauseMenuViewer viewer = new PauseMenuViewer(MenuImages.PAUSE, new Position(0, 0));
        viewer.draw(gui);

        verify(gui, never()).clear();
        verify(gui, never()).refresh();
    }
}
