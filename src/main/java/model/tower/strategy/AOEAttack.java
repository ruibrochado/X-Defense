package model.tower.strategy;

import model.enemy.Enemy;
import model.Position;
import java.util.ArrayList;
import java.util.List;

public class AOEAttack implements AttackStrategy{
    @Override
    public List<Enemy> selectTargets(Position towerPos, int range, List<Enemy> enemies) {
        List<Enemy> out = new ArrayList<>();
        int r2 = range * range;

        for (Enemy e : enemies) {
            if (e == null || !e.isAlive()) continue;
            Position ep = e.getPosition();

            int dx = ep.getX() - towerPos.getX();
            int dy = ep.getY() - towerPos.getY();
            int dist2 = dx * dx + dy * dy;

            if (dist2 <= r2) out.add(e);
        }
        return out;
    }
}
