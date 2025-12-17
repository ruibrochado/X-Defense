package model.map.route.strategy;

import model.Position;

import java.util.List;

public interface PathStrategy {
    List<Position> getPath();
}
