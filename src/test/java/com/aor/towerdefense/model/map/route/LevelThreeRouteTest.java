package com.aor.towerdefense.model.map.route;

import com.aor.towerdefense.model.Position;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class LevelThreeRouteTest {

    @Test
    void defineReferencePoints_isNotEmpty_andHasStableKeyPoints() {
        LevelThreeRoute r = new LevelThreeRoute();
        List<Position> refs = r.defineReferencePoints();

        // If PIT mutates the return to Collections.emptyList(), this must fail.
        assertNotNull(refs);
        assertFalse(refs.isEmpty());

        // Minimal but strong enough: stable endpoints + a few internal waypoints.
        assertEquals(new Position(1, 30), refs.get(0));
        assertEquals(new Position(73, 4), refs.get(refs.size() - 1));

        assertTrue(refs.contains(new Position(61, 30)));
        assertTrue(refs.contains(new Position(57, 18)));
        assertTrue(refs.contains(new Position(12, 5)));

        // Optional: expected number of reference points (catches accidental removals/additions).
        assertEquals(28, refs.size());
    }
}
