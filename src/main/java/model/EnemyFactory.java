package model;

public class EnemyFactory {
    public static Enemy createEnemy(EnemyType type, Position pos){
        return new Enemy(pos, type);
    }
}
