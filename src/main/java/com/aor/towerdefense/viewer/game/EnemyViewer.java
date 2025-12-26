package com.aor.towerdefense.viewer.game;

import com.aor.towerdefense.gui.GUI;
import com.aor.towerdefense.model.enemy.Enemy;
import com.aor.towerdefense.viewer.Color;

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
