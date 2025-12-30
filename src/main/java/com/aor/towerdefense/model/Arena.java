package com.aor.towerdefense.model;

import com.aor.towerdefense.model.enemy.Enemy;

import java.util.ArrayList;
import java.util.List;

public class Arena {
    private final List<Enemy> enemies;
    private int damageTakenThisFrame = 0;
    private int coinsEarnedThisFrame = 0;

    public Arena() {
        this.enemies = new ArrayList<>();
    }

    public void addEnemy(Enemy enemy) {
        if (enemy != null) enemies.add(enemy);
    }

    public List<Enemy> getEnemiesSnapshot() {
        return List.copyOf(enemies);
    }

    public boolean hasEnemiesOnField() {
        return !enemies.isEmpty();
    }

    public void moveEnemies(long time_ms) {
        for (Enemy enemy : enemies) {
            enemy.move(time_ms);
        }
    }

    public void cleanupAndComputeFrameResult() {
        damageTakenThisFrame = 0; // resets the damage counter for this frame
        coinsEarnedThisFrame = 0; // resets the coin counter for this frame

        enemies.removeIf(enemy -> {
            if (enemy.hasReachedEnd()) {
                damageTakenThisFrame += enemy.getHealth();
                return true;
            }
            if (enemy.isDead()) {
                coinsEarnedThisFrame += enemy.getType().getReward();
                return true;
            }
            return false;
        });
    }

    public int getDamageTakenThisFrame() {
        return damageTakenThisFrame;
    }

    public int getCoinsEarnedThisFrame() {
        return coinsEarnedThisFrame;
    }
}
