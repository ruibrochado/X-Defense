package model;

import model.enemy.Enemy;
import model.tower.Tower;

import java.util.List;

public class TowerAttackSystem {
    public void update(long dtMs, List<Tower> towers, List<Enemy> enemies) {
        for (Tower t : towers) {
            t.update(dtMs, enemies);
        }
    }
}
