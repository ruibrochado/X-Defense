package com.aor.towerdefense.viewer.menu;

import com.aor.towerdefense.gui.GUI;
import com.aor.towerdefense.model.Position;
import com.aor.towerdefense.testutil.FakeGUI;
import org.junit.jupiter.api.Test;

import java.awt.image.BufferedImage;
import java.io.IOException;
import java.lang.reflect.Field;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

public class MainMenuViewerTest {

    private static BufferedImage spriteOf(MainMenuViewer v) throws Exception {
        Field f = MainMenuViewer.class.getDeclaredField("sprite");
        f.setAccessible(true);
        return (BufferedImage) f.get(v);
    }

    private static Position originOf(MainMenuViewer v) throws Exception {
        Field f = MainMenuViewer.class.getDeclaredField("origin");
        f.setAccessible(true);
        return (Position) f.get(v);
    }

    @Test
    void constructorCentersBannerHorizontally() throws Exception {
        int screenWidth = 10_000;

        GUI gui = new FakeGUI(screenWidth, 40);
        MainMenuViewer viewer = new MainMenuViewer(gui);

        BufferedImage sprite = spriteOf(viewer);
        Position origin = originOf(viewer);

        int expectedX = (screenWidth - sprite.getWidth()) / 2;

        assertEquals(expectedX, origin.getX());
        assertEquals(5, origin.getY());
    }

    @Test
    void drawRendersSomePixels() throws IOException {
        FakeGUI gui = new FakeGUI(10_000, 40);

        MainMenuViewer viewer = new MainMenuViewer(gui);
        viewer.draw();

        assertFalse(gui.drawPixels.isEmpty());
    }
}
