package com.aor.towerdefense.viewer;

import com.aor.towerdefense.gui.GUI;
import com.aor.towerdefense.model.Position;
import com.aor.towerdefense.viewer.render.ImageRenderer;
import org.junit.jupiter.api.Test;
import org.mockito.InOrder;

import java.awt.image.BufferedImage;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

public class ImageRendererTest {

    @Test
    void draw_withNullSprite_doesNothing() {
        GUI gui = mock(GUI.class);

        ImageRenderer.draw(gui, null, new Position(0, 0));

        verifyNoInteractions(gui);
    }

    @Test
    void draw_drawsOnlyNonTransparentPixels_withExactOriginOffset_andExactRgbExtraction() {
        BufferedImage img = new BufferedImage(3, 2, BufferedImage.TYPE_INT_ARGB);

        img.setRGB(0, 0, 0xFF123456); // R=18, G=52, B=86
        img.setRGB(1, 0, 0xFF0A0B0C); // R=10, G=11, B=12
        img.setRGB(2, 0, 0x00000000); // transparent
        img.setRGB(2, 1, 0xFF8091A2); // R=128, G=145, B=162

        GUI gui = mock(GUI.class);
        Position origin = new Position(10, 20);

        ImageRenderer.draw(gui, img, origin);

        verify(gui, times(3)).drawPixel(any(Position.class), anyInt(), anyInt(), anyInt());

        InOrder inOrder = inOrder(gui);
        inOrder.verify(gui).drawPixel(new Position(10, 20), 18, 52, 86);
        inOrder.verify(gui).drawPixel(new Position(11, 20), 10, 11, 12);
        inOrder.verify(gui).drawPixel(new Position(12, 21), 128, 145, 162);

        verify(gui, never()).drawPixel(eq(new Position(12, 20)), anyInt(), anyInt(), anyInt());
    }
}