package com.aor.towerdefense.viewer.menu;

import com.aor.towerdefense.gui.GUI;
import com.aor.towerdefense.model.Position;
import com.aor.towerdefense.viewer.Color;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

public class OptionsMenuViewerTest {

    private static Object getPrivateField(Object target) throws Exception {
        var f = target.getClass().getDeclaredField("spriteViewer");
        f.setAccessible(true);
        return f.get(target);
    }

    @Test
    public void testDrawRendersPixels() throws IOException {
        GUI gui = mock(GUI.class);

        OptionsMenuViewer viewer = new OptionsMenuViewer(MenuImages.OPTIONS, new Position(0, 0));
        viewer.draw(gui);

        verify(gui, atLeastOnce()).drawPixel(any(Position.class), anyInt(), anyInt(), anyInt());
        verify(gui, never()).clear();
        verify(gui, never()).refresh();
    }

    @Test
    void drawVolumeBarBuildsExactBarAt50Percent() throws IOException {
        GUI gui = mock(GUI.class);

        OptionsMenuViewer viewer = new OptionsMenuViewer(MenuImages.OPTIONS, new Position(0, 0));
        viewer.drawVolumeBar(gui, 50);

        verify(gui).drawText(eq(new Position(43, 18)), eq("MUSIC"), eq(Color.WHITE), eq(Color.BLACK));

        ArgumentCaptor<String> cap = ArgumentCaptor.forClass(String.class);
        verify(gui).drawText(eq(new Position(35, 20)), cap.capture(), eq(Color.WHITE), eq(Color.BLACK));

        assertEquals("[██████████----------] 50%", cap.getValue());
    }

    @Test
    void drawVolumeBarBuildsExactBarAt25PercentAndKeepsLength20() throws IOException {
        GUI gui = mock(GUI.class);

        OptionsMenuViewer viewer = new OptionsMenuViewer(MenuImages.OPTIONS, new Position(0, 0));
        viewer.drawVolumeBar(gui, 25);

        ArgumentCaptor<String> cap = ArgumentCaptor.forClass(String.class);
        verify(gui).drawText(eq(new Position(35, 20)), cap.capture(), eq(Color.WHITE), eq(Color.BLACK));

        String text = cap.getValue();
        assertEquals("[█████---------------] 25%", text);

        String inside = text.substring(text.indexOf('[') + 1, text.indexOf(']'));
        assertEquals(20, inside.length());
    }

    @Test
    void setMenuReplacesSpriteViewerUsingNewMenuResource() throws Exception {
        OptionsMenuViewer viewer = new OptionsMenuViewer(MenuImages.OPTIONS, new Position(0, 0));

        Object sv1 = getPrivateField(viewer);
        assertNotNull(sv1);

        viewer.setMenu(MenuImages.GAMEOVER);

        Object sv2 = getPrivateField(viewer);
        assertNotNull(sv2);


        assertNotSame(sv1, sv2);

    }

}
