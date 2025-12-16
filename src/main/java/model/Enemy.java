package model;
import viewer.Color;

public class Enemy extends Element {
    private final EnemyType type;
    private int health;

    public Enemy(Position position, EnemyType type) {
        super(position);
        this.type = type;
        this.health = type.getMaxHealth();
    }

    public Enemy(int x, int y, EnemyType type) {
        super(x, y);
        this.type = type;
        this.health = type.getMaxHealth();
    }

    public EnemyType getType() {
        return type;
    }

    public int getHealth() {
        return health;
    }

    public boolean isAlive() {
        return health > 0;
    }

    public void takeDamage(int amount) {
        if (amount <= 0 || !isAlive()) return;

        health -= amount;
        if (health < 0) health = 0;
    }

    public Color getColor() {
        return type.getColor();
    }
}
