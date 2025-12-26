package com.aor.towerdefense.viewer.game;

import com.aor.towerdefense.gui.GUI;
import com.aor.towerdefense.model.Position;
import com.aor.towerdefense.model.map.MapModel;
import com.aor.towerdefense.viewer.render.ImageRenderer;

public class MapViewer {
    private final MapModel map;
    private final Position origin;

    public MapViewer(MapModel map, Position origin) {
        this.map = map;
        this.origin = origin;
    }

    public void draw(GUI gui) {
        ImageRenderer.draw(gui, map.getSprite(), origin);
    }
}
