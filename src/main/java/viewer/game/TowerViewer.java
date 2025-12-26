package viewer.game;

import gui.GUI;
import model.Position;
import model.tower.Tower;
import model.tower.TowerType;
import viewer.Color;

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
