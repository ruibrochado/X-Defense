package com.aor.towerdefense.model.enemy;

import com.aor.towerdefense.model.Position;

import java.util.List;

public class EnemyFactory {
    public static Enemy createEnemy(EnemyType type, List<Position> path) {
        return new Enemy(type, path);
    }
}
