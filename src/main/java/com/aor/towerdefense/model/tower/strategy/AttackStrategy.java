package com.aor.towerdefense.model.tower.strategy;

import com.aor.towerdefense.model.Position;
import com.aor.towerdefense.model.enemy.Enemy;

import java.util.ArrayList;
import java.util.List;

public interface AttackStrategy {
    List<Enemy> selectTargets(Position towerPos, int range, List<Enemy> enemies);

    default int dist2(Position a, Position b) {
        int dx = a.getX() - b.getX();
        int dy = a.getY() - b.getY();
        return dx * dx + dy * dy;
    }

    default List<Enemy> livingInRange(Position towerPos, int range, List<Enemy> enemies) {
        List<Enemy> out = new ArrayList<>();
        int r2 = range * range;

        for (Enemy e : enemies) {
            if (e == null || e.isDead()) continue;

            Position ep = e.getPosition();
            if (dist2(towerPos, ep) <= r2) {
                out.add(e);
            }
        }
        return out;
    }

    default List<Enemy> pickOneInRange(Position towerPos, int range, List<Enemy> enemies, boolean pickClosest) {
        List<Enemy> candidates = livingInRange(towerPos, range, enemies);

        Enemy best = null;
        int bestD2 = pickClosest ? Integer.MAX_VALUE : -1;

        for (Enemy e : candidates) {
            int d2 = dist2(towerPos, e.getPosition());

            if (pickClosest) {
                if (d2 < bestD2) {
                    bestD2 = d2;
                    best = e;
                }
            } else {
                if (d2 > bestD2) {
                    bestD2 = d2;
                    best = e;
                }
            }
        }

        return best == null ? List.of() : List.of(best);
    }
}

