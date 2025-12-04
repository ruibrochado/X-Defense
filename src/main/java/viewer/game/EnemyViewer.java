package viewer.game;

import gui.GUI;
import model.Enemy;

public class EnemyViewer {
    public void draw(GUI gui, Enemy enemy) {
        gui.drawChar(enemy.getPosition(), 'X', enemy.getColor());
    }
}
