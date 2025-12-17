package model.enemy;
import model.Element;
import model.Position;
import model.map.LevelOneRoute;

import java.util.List;

public class Enemy extends Element {
    private final EnemyType type;
    private int health; //vida atual

    //controlo de tempo
    private long lastMoveTime = 0;
    private final int moveDelay;
    //lista completa
    private List<Position> path;
    //posição atual (na lista)
    private int pathIndex;

    public Enemy(EnemyType type) {
        //Obtém ou cria(se for o primeiro a fazer isto) o caminho completo
        super(LevelOneRoute.getFullPath().get(0).getX(),
                LevelOneRoute.getFullPath().get(0).getY());
        this.type = type;
        this.health = type.getMaxHealth();

        this.moveDelay = type.getMoveDelay();
        this.path = LevelOneRoute.getFullPath();
        this.pathIndex = 0;
    }

    public void move(long currentTime) {
        //verificar se já passou tempo suficiente para se mexer
        if ( currentTime - lastMoveTime >= moveDelay){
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

    public boolean isAlive() {
        return health > 0;
    }

    public void takeDamage(int amount) {
        if (amount <= 0 || !isAlive()) return;

        health -= amount;
        if (health < 0) health = 0;
    }

    public boolean hasReachedEnd() {
        return pathIndex >= path.size() - 1;
    }

}
