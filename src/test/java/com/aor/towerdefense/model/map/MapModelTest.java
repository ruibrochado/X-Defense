package com.aor.towerdefense.model.map;

import com.aor.towerdefense.model.Position;
import com.aor.towerdefense.testutil.TestUtils;
import org.junit.jupiter.api.Test;

import java.awt.image.BufferedImage;
import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

public class MapModelTest {

    @Test
    void loadsMapAndProvidesDimensionsAndBuildability() throws IOException {
        MapModel map = new MapModel(MapNumber.MAP1);

        assertEquals(MapNumber.MAP1, map.getCurrentMap());
        assertTrue(map.getWidth() > 0);
        assertTrue(map.getHeight() > 0);

        Position buildable = TestUtils.findBuildable(map);
        assertTrue(map.isBuildable(buildable));

        assertFalse(map.isBuildable(new Position(-1, 0)));
        assertFalse(map.isBuildable(new Position(0, -1)));
        assertFalse(map.isBuildable(new Position(map.getWidth(), 0)));
        assertFalse(map.isBuildable(new Position(0, map.getHeight())));
    }

    @Test
    void setMapChangesCurrentMap() throws IOException {
        MapModel map = new MapModel(MapNumber.MAP1);
        map.setMap(MapNumber.MAP2);
        assertEquals(MapNumber.MAP2, map.getCurrentMap());
        assertNotNull(map.getPathStrategy());
    }

    @Test
    void getSpriteIsNotNull() throws IOException {
        MapModel map = new MapModel(MapNumber.MAP1);
        assertNotNull(map.getSprite()); // mata getSprite -> null
    }

    @Test
    void isBuildableOutOfBoundsExactEdgesReturnFalseAndDoNotThrow() throws IOException {
        MapModel map = new MapModel(MapNumber.MAP1);
        int w = map.getWidth();
        int h = map.getHeight();

        assertDoesNotThrow(() -> assertFalse(map.isBuildable(new Position(0, h))));
        assertDoesNotThrow(() -> assertFalse(map.isBuildable(new Position(w, 0))));
        assertDoesNotThrow(() -> assertFalse(map.isBuildable(new Position(w, h - 1))));
        assertDoesNotThrow(() -> assertFalse(map.isBuildable(new Position(w - 1, h))));
    }

    @Test
    void forbiddenOpaquePixelIsNotBuildable() throws IOException {
        boolean foundForbiddenOpaquePixel = false;

        for (MapNumber mn : MapNumber.values()) {
            MapModel map = new MapModel(mn);
            BufferedImage img = map.getSprite();

            for (int y = 0; y < img.getHeight() && !foundForbiddenOpaquePixel; y++) {
                for (int x = 0; x < img.getWidth() && !foundForbiddenOpaquePixel; x++) {
                    int argb = img.getRGB(x, y);
                    int alpha = (argb >>> 24);
                    if (alpha == 0) continue; // garante que exercita a linha 62 e não o branch do alpha==0

                    int rgb = argb & 0x00FFFFFF;
                    if (mn.getForbiddenRgb().contains(rgb)) {
                        foundForbiddenOpaquePixel = true;
                        assertFalse(map.isBuildable(new Position(x, y)));
                    }
                }
            }

            if (foundForbiddenOpaquePixel) break;
        }

        assertTrue(foundForbiddenOpaquePixel);
    }
}
