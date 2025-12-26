import com.aor.towerdefense.model.Position;
import com.aor.towerdefense.model.tower.Tower;
import com.aor.towerdefense.model.tower.TowerFactory;
import com.aor.towerdefense.model.tower.TowerType;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TowerTest {

    @Test
    public void samePositionTest() {
        Position position = new Position(1, 2);

        TowerFactory factory = new TowerFactory();
        Tower tower1 = factory.create(TowerType.CLOSE_RANGE, new Position(1, 2));
        Tower tower2 = factory.create(TowerType.CLOSE_RANGE, position);

        assertEquals(tower1.getPosition().getX(), tower2.getPosition().getX());
        assertEquals(tower1.getPosition().getY(), tower2.getPosition().getY());
    }
}
