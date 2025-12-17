    package model.tower.strategy;

    import model.Enemy;
    import model.Position;
    import java.util.ArrayList;
    import java.util.List;

    public class  CloseAttack implements AttackStrategy {
        @Override
        public List<Enemy> selectTargets(Position towerPos, int range, List<Enemy> enemies) {
            Enemy best = null;
            int bestDist2 = Integer.MAX_VALUE;
            int r2 = range * range;

            for (Enemy e : enemies) {
                if (e == null || !e.isAlive()) continue;
                Position ep = e.getPosition();

                int dx = ep.getX() - towerPos.getX();
                int dy = ep.getY() - towerPos.getY();
                int dist2 = dx * dx + dy * dy;

                if (dist2 <= r2 && dist2 < bestDist2) {
                    bestDist2 = dist2;
                    best = e;
                }
            }

            List<Enemy> out = new ArrayList<>();
            if (best != null) out.add(best);
            return out;
        }
    }

