package model.tower.strategy;

import model.Enemy;
import model.Position;
import java.util.List;

public interface AttackStrategy {
    List<Enemy> selectTargets(Position towerPos, int range, List<Enemy> enemies);
}
