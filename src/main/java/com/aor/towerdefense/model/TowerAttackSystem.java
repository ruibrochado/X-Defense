package com.aor.towerdefense.model;

import com.aor.towerdefense.model.enemy.Enemy;
import com.aor.towerdefense.model.tower.Tower;

import java.util.List;

public class TowerAttackSystem {
    public void update(long dtMs, List<Tower> towers, List<Enemy> enemies) {
        for (Tower t : towers) {
            t.update(dtMs, enemies);
        }
    }
}
