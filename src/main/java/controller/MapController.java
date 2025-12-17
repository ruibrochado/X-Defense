package controller;

import model.Position;
import model.game.GameSession;
import model.tower.TowerType;

public class MapController {
    private final GameSession session;

    private TowerType placingType = null;
    private Position preview = null;

    private long invalidFlashUntilMs = 0;
    private static final long INVALID_FLASH_DURATION_MS = 600;
    private static final long BLINK_PERIOD_MS = 120;

    public MapController(GameSession session) {
        this.session = session;
    }

    public void selectTower(TowerType type) {
        placingType = type;
        preview = null;
        invalidFlashUntilMs = 0;
    }

    public TowerType getPlacingType() { return placingType; }
    public Position getPreview() { return preview; }

    public void onMapClick(Position p) {
        if (placingType == null) return;

        if (preview == null || !preview.equals(p)) {
            preview = p;
            invalidFlashUntilMs = 0;
            return;
        }

        boolean placed = session.placeTower(p, placingType);
        if (placed) {
            placingType = null;
            preview = null;
        }else  {
            invalidFlashUntilMs = System.currentTimeMillis() + INVALID_FLASH_DURATION_MS;
        }
    }

    public boolean isInvalidFlashActive() {
        return System.currentTimeMillis() < invalidFlashUntilMs;
    }

    public boolean isInvalidBlinkOn() {
        if (!isInvalidFlashActive()) return false;
        long phase = (System.currentTimeMillis() / BLINK_PERIOD_MS) % 2;
        return phase == 0;
    }

    public boolean startWave() {
        return session.startNextWave();
    }
}
