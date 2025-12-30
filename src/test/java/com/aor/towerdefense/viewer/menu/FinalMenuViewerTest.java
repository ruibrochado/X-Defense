package com.aor.towerdefense.viewer.menu;

import com.aor.towerdefense.gui.GUI;
import com.aor.towerdefense.model.Position;
import com.aor.towerdefense.viewer.game.SpriteViewer;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Field;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.mockito.Mockito.*;

public class FinalMenuViewerTest {

    private static Object getPrivate(Object target) throws Exception {
        Field f = target.getClass().getDeclaredField("spriteViewer");
        f.setAccessible(true);
        return f.get(target);
    }

    @Test
    void constructorCreatesSpriteViewer() throws Exception {
        MenuImages first = MenuImages.values()[0];

        FinalMenuViewer viewer = new FinalMenuViewer(first, new Position(0, 0));

        Object sv = getPrivate(viewer);
        assertNotNull(sv);
    }

    @Test
    void setMenuReplacesSpriteViewerInstance() throws Exception {
        MenuImages[] menus = MenuImages.values();
        MenuImages first = menus[0];

        FinalMenuViewer viewer = new FinalMenuViewer(first, new Position(0, 0));

        Object sv1 = getPrivate(viewer);
        assertNotNull(sv1);

        if (menus.length > 1) {
            MenuImages second = menus[1];
            viewer.setMenu(second);

            Object sv2 = getPrivate(viewer);
            assertNotNull(sv2);
            assertNotSame(sv1, sv2);
        }
    }

    @Test
    void drawDelegatesToSpriteViewer() throws Exception {
        MenuImages first = MenuImages.values()[0];
        FinalMenuViewer viewer = new FinalMenuViewer(first, new Position(0, 0));

        SpriteViewer spriteViewer = mock(SpriteViewer.class);
        Field f = FinalMenuViewer.class.getDeclaredField("spriteViewer");
        f.setAccessible(true);
        f.set(viewer, spriteViewer);

        GUI gui = mock(GUI.class);
        viewer.draw(gui);

        verify(spriteViewer, times(1)).draw(gui);
        verifyNoInteractions(gui);
    }
}
