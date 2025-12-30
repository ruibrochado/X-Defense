package com.aor.towerdefense.model.enemy;

import com.aor.towerdefense.model.Element;
import com.aor.towerdefense.model.Position;

import java.util.List;

public class Enemy extends Element {
    private final EnemyType type;
    private final long moveDelay;
    //lista completa
    private final List<Position> path;
    private int health; //vida atual
    //controlo de tempo
    private long lastMoveTime = 0;
    //posição atual (na lista)
    private int pathIndex;

    public Enemy(EnemyType type, List<Position> path) {
        //Obtém ou cria(se for o primeiro a fazer isto) o caminho completo
        super(path.getFirst().getX(), path.getFirst().getY());

        this.type = type;
        this.health = type.getMaxHealth();

        this.moveDelay = type.getMoveDelay();
        this.path = List.copyOf(path);
        this.pathIndex = 0;
    }

    public void move(long currentTime) {
        //verificar se já passou tempo suficiente para se mexer
        if (currentTime - lastMoveTime >= moveDelay) {
            // verifica se ainda existe mais caminho
            if (pathIndex < path.size() - 1) {
                pathIndex++;

                // pega a próxima coordenada
                Position nextPosition = path.get(pathIndex);

                // atualiza a posição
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