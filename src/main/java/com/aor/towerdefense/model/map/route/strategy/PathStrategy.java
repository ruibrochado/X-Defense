package com.aor.towerdefense.model.map.route.strategy;

import com.aor.towerdefense.model.Position;

import java.util.List;

/**
 * return an immutable list of positions representing the route.
 */
public interface PathStrategy {
    List<Position> getPath();
}
