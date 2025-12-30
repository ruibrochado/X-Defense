package com.aor.towerdefense.viewer.menu;

import com.aor.towerdefense.gui.GUI;
import com.aor.towerdefense.model.Position;
import com.aor.towerdefense.viewer.game.SpriteViewer;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Field;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assumptions.assumeTrue;
import static org.mockito.Mockito.*;

class LevelWonMenuViewerTest {

    private static Object getPrivateField(Object target) throws Exception {
        Field f = target.getClass().getDeclaredField("spriteViewer");
        f.setAccessible(true);
        return f.get(target);
    }

    @Test
    void constructorCreatesSpriteViewer() throws Exception {
        MenuImages menu = MenuImages.values()[0];
        LevelWonMenuViewer viewer = new LevelWonMenuViewer(menu, new Position(0, 0));

        Object sv = getPrivateField(viewer);
        assertNotNull(sv);
    }

    @Test
    void setMenuReplacesSpriteViewerInstance() throws Exception {
        MenuImages[] menus = MenuImages.values();
        assumeTrue(menus.length >= 2);

        LevelWonMenuViewer viewer = new LevelWonMenuViewer(menus[0], new Position(0, 0));

        Object sv1 = getPrivateField(viewer);

        viewer.setMenu(menus[1]);

        Object sv2 = getPrivateField(viewer);
        assertNotNull(sv2);
        assertNotSame(sv1, sv2);
    }

    @Test
    void drawDelegatesToSpriteViewer() throws Exception {
        MenuImages menu = MenuImages.values()[0];
        LevelWonMenuViewer viewer = new LevelWonMenuViewer(menu, new Position(0, 0));

        SpriteViewer spriteViewer = mock(SpriteViewer.class);
        Field f = LevelWonMenuViewer.class.getDeclaredField("spriteViewer");
        f.setAccessible(true);
        f.set(viewer, spriteViewer);

        GUI gui = mock(GUI.class);
        viewer.draw(gui);

        verify(spriteViewer, times(1)).draw(gui);
    }
}
