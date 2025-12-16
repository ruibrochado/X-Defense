package model.tower;

import model.Enemy;
import model.Position;
import java.util.List;

public class LongRangeTower extends Tower {
    public LongRangeTower(Position pos) {
        super(pos, TowerType.LONG_RANGE);
    }

    public LongRangeTower(int x, int y) {
        this(new Position(x, y));
    }

    @Override
    protected boolean tryAttack(List<Enemy> enemies) {
        Enemy target = null;
        int bestDist2 = -1;

        for (Enemy e : enemies) {
            if (!e.isAlive()) continue;

            Position ep = e.getPosition();
            if (!isInRange(ep)) continue;

            int dx = ep.getX() - position.getX();
            int dy = ep.getY() - position.getY();
            int dist2 = dx * dx + dy * dy;

            if (dist2 > bestDist2) {
                bestDist2 = dist2;
                target = e;
            }
        }

        if (target == null) return false;

        target.takeDamage(damage);
        return true;
    }
}
