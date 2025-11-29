import model.Position;
import model.Tower;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TowerTest {
    @Test
    public void SamePositionTest() {
        Position position = new Position(1, 2);
        Tower tower1 = new Tower(1, 2);
        Tower tower2 = new Tower(position);

        assertEquals(tower1.getPosition().getX(), tower2.getPosition().getX());
        assertEquals(tower1.getPosition().getY(), tower2.getPosition().getY());
    }
}
