package com.aor.towerdefense.model.map.route;

import com.aor.towerdefense.model.Position;

import java.util.List;

public class LevelOneRoute extends Route {


    // key-points in the map (hand-picked)
    @Override
    protected List<Position> defineReferencePoints() {
        return List.of(
                new Position(1, 30),
                new Position(61, 30),
                new Position(61, 29),
                new Position(66, 29),
                new Position(66, 28),
                new Position(67, 28),
                new Position(67, 21),
                new Position(66, 21),
                new Position(66, 20),
                new Position(65, 20),
                new Position(65, 19),
                new Position(57, 19),
                new Position(57, 18),
                new Position(8, 18),
                new Position(8, 17),
                new Position(7, 17),
                new Position(7, 16),
                new Position(6, 16),
                new Position(6, 8),
                new Position(7, 8),
                new Position(7, 7),
                new Position(9, 7),
                new Position(9, 6),
                new Position(12, 6),
                new Position(12, 5),
                new Position(66, 5),
                new Position(66, 4),
                new Position(73, 4)
        );
    }
}
