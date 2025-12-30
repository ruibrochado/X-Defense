package com.aor.towerdefense.testutil;

import com.aor.towerdefense.model.Position;
import com.aor.towerdefense.model.map.MapModel;

import java.lang.reflect.Field;

public final class TestUtils {
    private TestUtils() {
    }

    public static Position findBuildable(MapModel map) {
        for (int y = 1; y < map.getHeight() - 1; y++) {
            for (int x = 1; x < map.getWidth() - 1; x++) {
                Position p = new Position(x, y);
                if (map.isBuildable(p)) return p;
            }
        }
        throw new IllegalStateException("No buildable tile found");
    }

    public static Position findNonBuildable(MapModel map) {
        for (int y = 1; y < map.getHeight() - 1; y++) {
            for (int x = 1; x < map.getWidth() - 1; x++) {
                Position p = new Position(x, y);
                if (!map.isBuildable(p)) return p;
            }
        }
        throw new IllegalStateException("No non-buildable tile found");
    }

    public static void setPrivateInt(Object target, String fieldName, int value) {
        try {
            Field f = target.getClass().getDeclaredField(fieldName);
            f.setAccessible(true);
            f.setInt(target, value);
        } catch (Exception e) {
            throw new IllegalStateException("Failed to set field " + fieldName, e);
        }
    }

    public static Object getPrivate(Object target, String fieldName) {
        try {
            Field f = target.getClass().getDeclaredField(fieldName);
            f.setAccessible(true);
            return f.get(target);
        } catch (Exception e) {
            throw new IllegalStateException("Failed to get field " + fieldName, e);
        }
    }
}
