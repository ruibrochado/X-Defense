package com.aor.towerdefense.model.map.route.strategy;

import com.aor.towerdefense.model.Position;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class MapThreeStrategyTest {

    private static Random fixedChoice(int value) {
        return new Random() {
            @Override
            public int nextInt(int bound) {
                return Math.floorMod(value, bound);
            }
        };
    }

    @Test
    void choice0_returnsUpperHorizontalRoute_y11_withAllPositions() {
        PathStrategy s = new MapThreeStrategy(fixedChoice(0));
        List<Position> path = s.getPath();

        assertEquals(73, path.size());
        assertEquals(new Position(1, 11), path.get(0));
        assertEquals(new Position(73, 11), path.get(path.size() - 1));

        for (int i = 0; i < 73; i++) {
            assertEquals(new Position(1 + i, 11), path.get(i));
        }
    }

    @Test
    void choice1_returnsLowerHorizontalRoute_y22_withAllPositions() {
        PathStrategy s = new MapThreeStrategy(fixedChoice(1));
        List<Position> path = s.getPath();

        assertEquals(73, path.size());
        assertEquals(new Position(1, 22), path.get(0));
        assertEquals(new Position(73, 22), path.get(path.size() - 1));

        for (int i = 0; i < 73; i++) {
            assertEquals(new Position(1 + i, 22), path.get(i));
        }
    }

    @Test
    void choice2_returnsLeftVerticalRoute_x27_withAllPositions() {
        PathStrategy s = new MapThreeStrategy(fixedChoice(2));
        List<Position> path = s.getPath();

        assertEquals(35, path.size());
        assertEquals(new Position(27, 1), path.get(0));
        assertEquals(new Position(27, 35), path.get(path.size() - 1));

        for (int i = 0; i < 35; i++) {
            assertEquals(new Position(27, 1 + i), path.get(i));
        }
    }

    @Test
    void choice3_returnsRightVerticalRoute_x51_withAllPositions() {
        PathStrategy s = new MapThreeStrategy(fixedChoice(3));
        List<Position> path = s.getPath();

        assertEquals(35, path.size());
        assertEquals(new Position(51, 1), path.get(0));
        assertEquals(new Position(51, 35), path.get(path.size() - 1));

        for (int i = 0; i < 35; i++) {
            assertEquals(new Position(51, 1 + i), path.get(i));
        }
    }
}
