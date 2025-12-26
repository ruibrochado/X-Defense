package model.tower.strategy;

import model.Position;
import model.enemy.Enemy;

import java.util.List;

public class CloseAttack implements AttackStrategy {
    @Override
    public List<Enemy> selectTargets(Position towerPos, int range, List<Enemy> enemies) {
        return pickOneInRange(towerPos, range, enemies, true);
    }
}

