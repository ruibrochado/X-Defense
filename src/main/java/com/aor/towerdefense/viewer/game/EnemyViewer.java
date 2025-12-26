package viewer.game;

import gui.GUI;
import model.enemy.Enemy;
import viewer.Color;

public class EnemyViewer {
    public void draw(GUI gui, Enemy enemy) {
        Color color = switch (enemy.getType()) {
            case RED -> Color.RED;
            case BLUE -> Color.BLUE;
            case GREEN -> Color.GREEN;
            case YELLOW -> Color.YELLOW;
        };

        gui.drawChar(enemy.getPosition(), 'X', color);
    }
}
