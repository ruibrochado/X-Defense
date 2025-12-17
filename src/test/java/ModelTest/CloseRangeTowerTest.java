package ModelTest;

import model.CloseRangeTower;
import model.enemy.Enemy;
import model.enemy.EnemyType;
import model.Position;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class CloseRangeTowerTest {
    @Test
    void closeRangeTowerDamagesEnemyInRange() {
        CloseRangeTower t = new CloseRangeTower(new Position(10, 10));
        Enemy in = new Enemy(new Position(11, 10), EnemyType.GREEN);
        Enemy out = new Enemy(new Position(20, 20), EnemyType.GREEN);

        int hpIn = in.getHealth();
        int hpOut = out.getHealth();

        t.update(1.0, List.of(in, out)); // dt big enough to fire

        assertTrue(in.getHealth() < hpIn);
        assertEquals(hpOut, out.getHealth());
    }

}
