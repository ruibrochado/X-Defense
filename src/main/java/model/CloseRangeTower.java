package model;

import java.util.List;

public class CloseRangeTower extends Tower {
    public CloseRangeTower(Position pos) {
        super(pos, 2, 4, 2.0); // range, damage, attacks/sec (adjust balance)
    }

    public CloseRangeTower(int x, int y) {
        this(new Position(x, y));
    }

    @Override
    protected boolean tryAttack(List<Enemy> enemies) {
        Enemy target = null;
        int bestDist2 = Integer.MAX_VALUE;

        for (Enemy e : enemies) {
            if (!e.isAlive()) continue;

            Position ep = e.getPosition();
            if (!isInRange(ep)) continue;

            int dx = ep.getX() - position.getX();
            int dy = ep.getY() - position.getY();
            int dist2 = dx * dx + dy * dy;

            if (dist2 < bestDist2) {
                bestDist2 = dist2;
                target = e;
            }
        }

        if (target == null) return false;

        target.takeDamage(damage);
        return true;
    }
}

