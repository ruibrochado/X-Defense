package ModelTest;

import model.Position;
import model.enemy.Enemy;
import model.enemy.EnemyType;
import model.tower.Tower;
import model.tower.TowerFactory;
import model.tower.TowerType;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class CloseRangeTowerTest {

    @Test
    void closeRangeTowerDamagesEnemyInRange() {
        Tower t = new TowerFactory().create(TowerType.CLOSE_RANGE, new Position(10, 10));

        Enemy in  = new Enemy(EnemyType.GREEN, List.of(new Position(11, 10)));
        Enemy out = new Enemy(EnemyType.GREEN, List.of(new Position(20, 20)));

        int hpIn = in.getHealth();
        int hpOut = out.getHealth();

        t.update(1000L, List.of(in, out));

        assertTrue(in.getHealth() < hpIn);
        assertEquals(hpOut, out.getHealth());
    }
}
