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

    public Color getColor() {
        return type.getColor();
    }

}
