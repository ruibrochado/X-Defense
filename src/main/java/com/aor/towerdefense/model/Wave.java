package com.aor.towerdefense.model;

import com.aor.towerdefense.model.enemy.EnemyType;

import java.util.ArrayList;
import java.util.List;

public class Wave {
    private final List<EnemyType> enemiesToSpawn;

    public Wave() {
        this.enemiesToSpawn = new ArrayList<>();
    }

    public Wave addEnemy(EnemyType type, int count) {
        for (int i = 0; i < count; i++) {
            enemiesToSpawn.add(type);
        }
        return this;
    }

    public List<EnemyType> getEnemyList() {
        return new ArrayList<>(enemiesToSpawn);
    }
}
