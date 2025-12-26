package model.map.route.strategy;

import model.Position;

import java.util.List;

/**
 * return an immutable list of positions representing the route.
 */
public interface PathStrategy {
    List<Position> getPath();
}
