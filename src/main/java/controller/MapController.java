package controller;

import model.Position;
import model.game.GameSession;
import model.tower.TowerType;

public class MapController {
    private final GameSession session;

    private TowerType placingType = null;
    private Position preview = null;

    public MapController(GameSession session) {
        this.session = session;
    }

    public void selectTower(TowerType type) {
        placingType = type;
        preview = null;
    }

    public TowerType getPlacingType() { return placingType; }
    public Position getPreview() { return preview; }

    public void onMapClick(Position p) {
        if (placingType == null) return;

        if (preview == null || !preview.equals(p)) {
            preview = p;
            return;
        }

        boolean placed = session.placeTower(p, placingType);
        if (placed) {
            placingType = null;
            preview = null;
        }
    }
}
