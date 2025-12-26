package viewer.game;

import gui.GUI;
import model.Position;
import model.map.MapModel;
import viewer.render.ImageRenderer;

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
