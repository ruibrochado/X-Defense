package com.aor.towerdefense.viewer.menu;

import com.aor.towerdefense.gui.GUI;
import com.aor.towerdefense.model.Position;
import com.aor.towerdefense.viewer.game.SpriteViewer;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.lang.reflect.Field;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.*;

public class LevelWonMenuViewerTest {

    @Test
    void constructorSetsMenuAndGetCurrentMapReturnsIt() throws IOException {
        MenuImages first = MenuImages.values()[0];

        LevelWonMenuViewer viewer = new LevelWonMenuViewer(first, new Position(0, 0));

        assertEquals(first, viewer.getCurrentMap());
        assertNotNull(viewer.getCurrentMap());
    }

    @Test
    void setMenuUpdatesCurrentMenu() throws IOException {
        MenuImages[] menus = MenuImages.values();
        MenuImages first = menus[0];

        LevelWonMenuViewer viewer = new LevelWonMenuViewer(first, new Position(0, 0));
        assertEquals(first, viewer.getCurrentMap());

        if (menus.length > 1) {
            MenuImages second = menus[1];
            viewer.setMenu(second);

            assertEquals(second, viewer.getCurrentMap());
            assertNotNull(viewer.getCurrentMap());
        }
    }

    @Test
    void drawDelegatesToSpriteViewer() throws Exception {
        MenuImages first = MenuImages.values()[0];
        LevelWonMenuViewer viewer = new LevelWonMenuViewer(first, new Position(0, 0));

        SpriteViewer spriteViewer = mock(SpriteViewer.class);
        Field f = LevelWonMenuViewer.class.getDeclaredField("spriteViewer");
        f.setAccessible(true);
        f.set(viewer, spriteViewer);

        GUI gui = mock(GUI.class);
        viewer.draw(gui);

        verify(spriteViewer, times(1)).draw(gui);
        verifyNoInteractions(gui);
    }
}
