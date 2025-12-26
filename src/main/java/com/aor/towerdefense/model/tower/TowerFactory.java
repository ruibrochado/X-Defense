package com.aor.towerdefense.model.tower;

import com.aor.towerdefense.model.Position;

public class TowerFactory {
    public Tower create(TowerType type, Position position) {
        return new Tower(position, type);
    }
}
