package com.aor.towerdefense.model;

import org.junit.jupiter.api.Test;

import java.util.Objects;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

public class PositionTest {

    @Test
    void equalityAndHashCode() {
        Position a = new Position(3, 4);
        Position b = new Position(3, 4);
        Position c = new Position(4, 3);

        assertEquals(a, b);
        assertEquals(a.hashCode(), b.hashCode());
        assertNotEquals(a, c);
        assertNotEquals(b, c);
    }

    @Test
    void settersUpdateCoordinates() {
        Position p = new Position(1, 2);
        p.setX(10);
        p.setY(20);

        assertEquals(10, p.getX());
        assertEquals(20, p.getY());
    }

    @Test
    void equalsHandlesOtherTypesAndNull() {
        Position p = new Position(1, 1);
        assertNotEquals(p, null);
        assertNotEquals(p, "x");
    }

    @Test
    void hashCodeMatchesObjectsHashAndIsNotConstant() {
        Position p = new Position(3, 4);
        Position q = new Position(3, 5);

        assertEquals(Objects.hash(3, 4), p.hashCode());
        assertEquals(Objects.hash(3, 5), q.hashCode());

        assertNotEquals(p.hashCode(), q.hashCode());
    }
}
