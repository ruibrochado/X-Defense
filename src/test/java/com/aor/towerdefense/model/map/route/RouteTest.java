package com.aor.towerdefense.model.map.route;

import com.aor.towerdefense.model.Position;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class RouteTest {

    @Test
    void levelTwoRouteHasContiguousStepsAndStableEndpoints() {
        Route r = new LevelTwoRoute();
        List<Position> path = r.getFullPath();

        assertFalse(path.isEmpty());
        assertEquals(new Position(32, 33), path.get(0));
        assertEquals(new Position(48, 1), path.get(path.size() - 1));

        for (int i = 1; i < path.size(); i++) {
            Position prev = path.get(i - 1);
            Position cur = path.get(i);
            int dx = Math.abs(cur.getX() - prev.getX());
            int dy = Math.abs(cur.getY() - prev.getY());
            assertTrue(dx <= 1);
            assertTrue(dy <= 1);
            assertTrue(dx + dy >= 1);
        }
    }

    @Test
    void levelOneRouteEndsAtExpectedPoint() {
        Route r = new LevelOneRoute();
        List<Position> path = r.getFullPath();
        assertEquals(new Position(1, 30), path.get(0));
        assertEquals(new Position(73, 4), path.get(path.size() - 1));
    }

    @Test
    void getFullPath_isCached_sameInstanceReturned() {
        class CountingRoute extends Route {
            int calls = 0;
            @Override
            protected List<Position> defineReferencePoints() {
                calls++;
                return List.of(new Position(1, 1), new Position(3, 1));
            }
        }

        CountingRoute r = new CountingRoute();

        List<Position> p1 = r.getFullPath();
        List<Position> p2 = r.getFullPath();

        assertSame(p1, p2);
        assertEquals(1, r.calls);
    }

    @Test
    void getFullPath_whenReferencePointsEmpty_returnsEmptyAndCaches() {
        class EmptyRoute extends Route {
            int calls = 0;
            @Override
            protected List<Position> defineReferencePoints() {
                calls++;
                return List.of();
            }
        }

        EmptyRoute r = new EmptyRoute();

        List<Position> p1 = r.getFullPath();
        List<Position> p2 = r.getFullPath();

        assertNotNull(p1);
        assertTrue(p1.isEmpty());
        assertSame(p1, p2);
        assertEquals(1, r.calls);
    }

}
