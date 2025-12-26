package model.tower;

import model.Position;

public class TowerFactory {
    public Tower create(TowerType type, Position position) {
        return new Tower(position, type);
    }
}
