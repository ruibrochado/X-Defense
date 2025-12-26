package com.aor.towerdefense.viewer.game;

import com.aor.towerdefense.gui.GUI;
import com.aor.towerdefense.model.Position;
import com.aor.towerdefense.model.tower.Tower;
import com.aor.towerdefense.model.tower.TowerType;
import com.aor.towerdefense.viewer.Color;

public class TowerViewer {

    public void draw(GUI gui, Tower tower) {
        Position p = tower.getPosition();

        TowerType type = tower.getType();
        char symbol = switch (type) {
            case CLOSE_RANGE -> 'C';
            case LONG_RANGE -> 'L';
            case AOE -> 'A';
        };

        Color color = switch (type) {
            case CLOSE_RANGE -> Color.GREEN;
            case LONG_RANGE -> Color.WHITE;
            case AOE -> Color.CYAN;
        };

        gui.drawChar(new Position(p.getX(), p.getY()), symbol, color);
    }
}
