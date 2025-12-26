package model.tower.strategy;

import model.enemy.Enemy;
import model.Position;
import java.util.List;

public class AOEAttack implements AttackStrategy{
    @Override
    public List<Enemy> selectTargets(Position towerPos, int range, List<Enemy> enemies) {
        return livingInRange(towerPos, range, enemies);
    }
}
