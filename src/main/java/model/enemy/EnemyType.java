package model.enemy;

public enum EnemyType {
    RED(2, 1, 5), // Color, speed, health
    BLUE(3, 2, 10),
    GREEN(4, 4, 20),
    YELLOW(6, 4, 20);
    private final int speed;
    private final int maxHealth;
    private final int reward;

    EnemyType(int speed, int maxHealth, int reward) {
        this.speed = speed;
        this.maxHealth = maxHealth;
        this.reward = reward;
    }

    // Getters
    public int getSpeed() { return speed; }
    public int getMaxHealth() { return maxHealth; }
    public int getReward() { return reward; }

    public int getMoveDelay() {
        return 1000 / speed;
    }
}
