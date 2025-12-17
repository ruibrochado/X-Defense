package model.enemy;

public class EnemyFactory {
    public static Enemy createEnemy(EnemyType type){
        return new Enemy(type);
    }
}
