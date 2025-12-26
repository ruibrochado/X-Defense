package com.aor.towerdefense.model.map.route.strategy;

import com.aor.towerdefense.model.Position;

import java.util.List;

public class FixedPathStrategy implements PathStrategy {
    private final List<Position> fixedPath;

    public FixedPathStrategy(List<Position> fixedPath) {
        this.fixedPath = fixedPath;
    }

    @Override
    public List<Position> getPath() {
        return fixedPath;
    }
}
