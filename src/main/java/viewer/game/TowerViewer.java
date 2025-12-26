package viewer.game;

import gui.GUI;
import model.Position;
import model.tower.Tower;
import model.tower.TowerType;

public class TowerViewer {

    public void draw(GUI gui, Tower tower){
        Position p = tower.getPosition();

        TowerType type = tower.getType();
        char symbol = switch (type) {
            case CLOSE_RANGE -> 'C';
            case LONG_RANGE  -> 'L';
            case AOE         -> 'A';
        };

        gui.drawChar(new Position(p.getX(), p.getY()), symbol, type.getColor());
    }
}
