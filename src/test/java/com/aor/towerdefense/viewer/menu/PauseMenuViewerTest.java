package com.aor.towerdefense.viewer.menu;

import com.aor.towerdefense.gui.GUI;
import com.aor.towerdefense.model.Position;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.lang.reflect.Field;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.mockito.Mockito.*;

public class PauseMenuViewerTest {

    private static Object getPrivate(Object target) throws Exception {
        Field f = target.getClass().getDeclaredField("spriteViewer");
        f.setAccessible(true);
        return f.get(target);
    }

    @Test
    void setMenuReplacesSpriteViewerInstance() throws Exception {
        PauseMenuViewer viewer = new PauseMenuViewer(MenuImages.PAUSE, new Position(0, 0));

        Object sv1 = getPrivate(viewer);
        assertNotNull(sv1);

        viewer.setMenu(MenuImages.OPTIONS);

        Object sv2 = getPrivate(viewer);
        assertNotNull(sv2);

        assertNotSame(sv1, sv2);
    }

    @Test
    void drawDelegatesToSpriteViewerWithoutClearingOrRefreshing() throws IOException {
        GUI gui = mock(GUI.class);

        PauseMenuViewer viewer = new PauseMenuViewer(MenuImages.PAUSE, new Position(0, 0));
        viewer.draw(gui);

        verify(gui, never()).clear();
        verify(gui, never()).refresh();
    }
}
