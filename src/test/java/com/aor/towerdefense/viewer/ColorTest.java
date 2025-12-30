package com.aor.towerdefense.viewer;

import com.googlecode.lanterna.TextColor;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertSame;

public class ColorTest {

    @Test
    void toTextColorIsNeverNullForAllEnumValues() {
        for (Color c : Color.values()) {
            assertNotNull(c.toTextColor(), "toTextColor() must not be null for " + c.name());
        }
    }

    @Test
    void toTextColorIsStablePerEnumConstant() {
        for (Color c : Color.values()) {
            TextColor a = c.toTextColor();
            TextColor b = c.toTextColor();
            assertSame(a, b, "toTextColor() should return the same instance for " + c.name());
        }
    }
}
