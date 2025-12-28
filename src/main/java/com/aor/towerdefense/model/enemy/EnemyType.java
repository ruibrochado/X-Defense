package com.aor.towerdefense.model.enemy;

public enum EnemyType {
    RED(2, 14, 5),
    BLUE(3, 30, 10),
    GREEN(4, 12, 7),
    YELLOW(6, 20, 15);
    private final int speed;
    private final int maxHealth;
    private final int reward;

    EnemyType(int speed, int maxHealth, int reward) {
        this.speed = speed;
        this.maxHealth = maxHealth;
        this.reward = reward;
    }

    // Getters
    public int getSpeed() {
        return speed;
    }

    public int getMaxHealth() {
        return maxHealth;
    }

    public int getReward() {
        return reward;
    }

    public long getMoveDelay() {
        return 1000 / speed;
    }
}
