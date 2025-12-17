package model;

import java.util.List;

public class EnemyFactory {
    public static Enemy createEnemy(EnemyType type, List<Position> path){
        return new Enemy(type,path);
    }
}
