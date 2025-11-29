import model.Position;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class PositionTest {
    @Test
    public void positionsCorrectly() throws IOException {
        Position position = new Position(1, 2);

        assertEquals(1, position.getX());
        assertEquals(2, position.getY());
    }
}
