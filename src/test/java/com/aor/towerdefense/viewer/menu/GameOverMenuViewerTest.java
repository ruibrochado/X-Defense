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

public class GameOverMenuViewerTest {

    @Test
    void constructorSetsMenuAndGetCurrentMapReturnsIt() throws IOException {
        MenuImages first = MenuImages.values()[0];

        GameOverMenuViewer viewer = new GameOverMenuViewer(first, new Position(0, 0));

        assertEquals(first, viewer.getCurrentMap());
        assertNotNull(viewer.getCurrentMap());
    }

    @Test
    void setMenuUpdatesCurrentMenu() throws IOException {
        MenuImages[] menus = MenuImages.values();
        MenuImages first = menus[0];

        GameOverMenuViewer viewer = new GameOverMenuViewer(first, new Position(0, 0));
        assertEquals(first, viewer.getCurrentMap());

        if (menus.length > 1) {
            MenuImages second = menus[1];
            viewer.setMenu(second);

            assertEquals(second, viewer.getCurrentMap());
        }
    }

    @Test
    void drawDelegatesToSpriteViewer() throws Exception {
        MenuImages first = MenuImages.values()[0];
        GameOverMenuViewer viewer = new GameOverMenuViewer(first, new Position(0, 0));

        SpriteViewer spriteViewer = mock(SpriteViewer.class);
        Field f = GameOverMenuViewer.class.getDeclaredField("spriteViewer");
        f.setAccessible(true);
        f.set(viewer, spriteViewer);

        GUI gui = mock(GUI.class);
        viewer.draw(gui);

        verify(spriteViewer, times(1)).draw(gui);
        verifyNoInteractions(gui);
    }
}
