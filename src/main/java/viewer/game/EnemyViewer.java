package viewer.game;

import gui.GUI;
import model.enemy.Enemy;
import viewer.Color;

public class EnemyViewer {
    public void draw(GUI gui, Enemy enemy) {
        Color color;

        switch (enemy.getType()) {
            case RED:   color = Color.RED; break;
            case BLUE:  color = Color.BLUE; break;
            case GREEN: color = Color.GREEN; break;
            case YELLOW: color = Color.YELLOW; break;
            default:    color = Color.BLACK; break;
        }

        gui.drawText(enemy.getPosition(), "X", color, Color.BLACK);
    }
}
