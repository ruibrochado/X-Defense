import com.aor.towerdefense.model.Position;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class PositionTest {
    @Test
    public void positionsCorrectly() {
        Position position = new Position(1, 2);

        assertEquals(1, position.getX());
        assertEquals(2, position.getY());
    }

    @Test
    public void testEquals() {
        Position p1 = new Position(3, 4);
        Position p2 = new Position(3, 4);
        Position p3 = new Position(3, 5);
        Position p4 = new Position(4, 4);

        assertEquals(p1, p2);
        assertEquals(p2, p1);
        assertNotEquals(p1, p3);
        assertNotEquals(p1, p4);
        assertNotEquals(p2, p3);
        assertNotEquals(p2, p4);
    }

    @Test
    public void testSettersCoordinates() {
        Position p = new Position(0, 0);

        p.setX(5);
        p.setY(6);

        assertEquals(5, p.getX());
        assertEquals(6, p.getY());
    }
}
