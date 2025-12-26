package com.aor.towerdefense.viewer.game;

import com.aor.towerdefense.gui.GUI;
import com.aor.towerdefense.model.Position;
import com.aor.towerdefense.viewer.Color;

public class RangeOverlayViewer {
    public void draw(GUI gui, int mapWidth, int mapHeight, Position center, int range, Color overlaycolor) {
        int r2 = range * range;

        for (int y = 0; y < mapHeight; y++) {
            for (int x = 0; x < mapWidth; x++) {
                int dx = x - center.getX();
                int dy = y - center.getY();
                if (dx * dx + dy * dy <= r2) {
                    gui.drawText(new Position(x, y), " ", Color.BLACK, overlaycolor);
                }
            }
        }
    }
}
