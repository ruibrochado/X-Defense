package com.aor.towerdefense.model.enemy;

import com.aor.towerdefense.model.Element;
import com.aor.towerdefense.model.Position;

import java.util.List;

public class Enemy extends Element {
    private final EnemyType type;
    private final long moveDelay;
    private final List<Position> path; //full path
    private int health; //current health
    private long lastMoveTime = 0;
    private int pathIndex;

    public Enemy(EnemyType type, List<Position> path) {
        //gets or creates the full path
        super(path.getFirst().getX(), path.getFirst().getY());

        this.type = type;
        this.health = type.getMaxHealth();

        this.moveDelay = type.getMoveDelay();
        this.path = List.copyOf(path);
        this.pathIndex = 0;
    }

    public void move(long currentTime) {
        if (currentTime - lastMoveTime >= moveDelay) {
            if (pathIndex < path.size() - 1) {
                pathIndex++;

                Position nextPosition = path.get(pathIndex);

                this.setPosition(nextPosition);
            }
            this.lastMoveTime = currentTime;
        }
    }

    public EnemyType getType() {
        return type;
    }

    public int getHealth() {
        return health;
    }

    public boolean isDead() {
        return health <= 0;
    }

    public void takeDamage(int amount) {
        if (amount <= 0 || isDead()) return;

        health -= amount;
        if (health < 0) health = 0;
    }

    public boolean hasReachedEnd() {
        return pathIndex >= path.size() - 1;
    }
}