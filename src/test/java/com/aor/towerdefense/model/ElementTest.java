package com.aor.towerdefense.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

public class ElementTest {

    @Test
    public void testGettersCoordinates() {
        Element p = new TestElement(new Position(3, 4));

        assertEquals(3, p.getX());
        assertEquals(4, p.getY());
    }

    @Test
    public void testSetPosition() {
        Element e = new TestElement(0, 0);

        Position newPos = new Position(7, 9);

        e.setPosition(newPos);

        assertSame(newPos, e.getPosition());

        assertEquals(7, e.getX());
        assertEquals(9, e.getY());
    }

    static class TestElement extends Element {
        public TestElement(Position position) {
            super(position);
        }

        public TestElement(int x, int y) {
            super(x, y);
        }
    }
}
