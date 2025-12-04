package model;

import viewer.Color;

public enum EnemyType {
    RED(Color.RED, 1, 5), // Color, speed, health
    BLUE(Color.BLUE, 1, 10),
    GREEN(Color.GREEN, 2, 20);
    private final Color color;
    private final int speed;
    private final int maxHealth;
    //private final int reward;

    EnemyType(Color color, int speed, int maxHealth) {
        this.color = color;
        this.speed = speed;
        this.maxHealth = maxHealth;
        //this.reward = reward;
    }

    // Getters
    public Color getColor() { return color; }
    public int getSpeed() { return speed; }
    public int getMaxHealth() { return maxHealth; }
    //public int getReward() { return reward; }
}
