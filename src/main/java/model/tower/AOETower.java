package model.tower;

import model.Enemy;
import model.Position;
import java.util.List;


public class AOETower extends Tower {

    public AOETower(Position pos) {
        super(pos, TowerType.AOE);
    }

    public AOETower(int x, int y) {
        this(new Position(x, y));
    }

    @Override
    protected boolean tryAttack(List<Enemy> enemies) {
        boolean hitSomeone = false;

        for (Enemy e : enemies) {
            if (!e.isAlive()) continue;
            if (!isInRange(e.getPosition())) continue;

            e.takeDamage(damage);
            hitSomeone = true;
        }

        return hitSomeone;
    }
}
