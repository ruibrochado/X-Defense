package com.aor.towerdefense.model.map.route;

import com.aor.towerdefense.model.Position;

import java.util.ArrayList;
import java.util.List;

public abstract class Route {
    private List<Position> fullPath = null;

    protected abstract List<Position> defineReferencePoints();

    public List<Position> getFullPath() {
        if (fullPath != null) {
            return fullPath;
        }

        fullPath = new ArrayList<>();
        List<Position> refPoints = defineReferencePoints();
        if (!refPoints.isEmpty()) {
            fullPath.add(refPoints.getFirst());
        }

        //iterates through all key-points and adds each point between them to the path list
        for (int i = 0; i < refPoints.size() - 1; i++) {
            Position start = refPoints.get(i);
            Position end = refPoints.get(i + 1);

            List<Position> segment = connectPoints(start, end);
            fullPath.addAll(segment);
        }

        return fullPath;
    }

    private List<Position> connectPoints(Position p1, Position p2) {
        List<Position> segment = new ArrayList<>();

        // returns 1 if p2>p1, -1 if p2<p1 and 0 if p2=p1
        int dx = Integer.compare(p2.getX(), p1.getX());
        int dy = Integer.compare(p2.getY(), p1.getY());

        int currX = p1.getX();
        int currY = p1.getY();

        // adds all points until p2
        while (currX != p2.getX() || currY != p2.getY()) {

            currX += dx;
            currY += dy;

            segment.add(new Position(currX, currY));
        }

        return segment;
    }
}
