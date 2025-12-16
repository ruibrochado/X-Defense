package model;

public class EnemyFactory {
    public static Enemy createEnemy(EnemyType type){
        return new Enemy(type);
    }
}
