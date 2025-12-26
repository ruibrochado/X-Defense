package model.tower.strategy;

import model.enemy.Enemy;
import model.Position;
import java.util.List;

public class  CloseAttack implements AttackStrategy {
    @Override
    public List<Enemy> selectTargets(Position towerPos, int range, List<Enemy> enemies) {
        return pickOneInRange(towerPos, range, enemies, true);
    }
}

