package controller;

import model.Position;
import model.GameSession;
import model.tower.Tower;
import model.tower.TowerType;
import model.tower.upgrade.UpgradeType;

public class MapController {
    private final GameSession session;

    private TowerType placingType = null;
    private Position preview = null;
    private Tower selectedTower = null;

    private long invalidFlashUntilMs = 0;
    private static final long INVALID_FLASH_DURATION_MS = 600;
    private static final long BLINK_PERIOD_MS = 120;

    private String uiMessage = null;
    private long uiMessageUntilMs = 0;
    private static final long UI_MESSAGE_DURATION_MS = 1200;

    public MapController(GameSession session) {
        this.session = session;
    }

    public void selectTower(TowerType type) {
        placingType = type;
        preview = null;
        selectedTower = null;
        invalidFlashUntilMs = 0;
    }

    public void cancelTower() {
        placingType = null;
        preview = null;
        invalidFlashUntilMs = 0;
        selectedTower = null;
    }

    public TowerType getPlacingType() { return placingType; }
    public Position getPreview() { return preview; }

    public Tower getSelectedTower() { return selectedTower; }

    public boolean shouldShowUpgrades() {
        return selectedTower != null && session.isBetweenWaves();
    }

    public void onMapClick(Position p) {
        if (placingType != null) {
            if (preview == null || !preview.equals(p)) {
                preview = p;
                invalidFlashUntilMs = 0;
                return;
            }

            boolean placed = session.placeTower(p, placingType);
            if (placed) {
                placingType = null;
                preview = null;
                invalidFlashUntilMs = 0;
                selectedTower = null; // garante que não fica overlay de seleção
            } else {
                invalidFlashUntilMs = System.currentTimeMillis() + INVALID_FLASH_DURATION_MS;

                if (session.getCoins() < placingType.getCost()) {
                    flashMessage("NO COINS");
                } else {
                    flashMessage("INVALID");
                }
            }
            return;
        }
        selectedTower = session.getTowerAt(p);
    }

    public boolean upgradeSelectedDamage() {
        if (selectedTower == null) return false;

        if (!session.isBetweenWaves()) return false;

        if (!selectedTower.canUpgrade(UpgradeType.DAMAGE)) return false;

        int cost = selectedTower.getNextUpgradeCost(UpgradeType.DAMAGE);
        if (cost > session.getCoins()) {
            flashMessage("NO COINS");
            return false;
        }

        return session.upgradeTower(selectedTower, UpgradeType.DAMAGE);
    }

    public boolean upgradeSelectedAttackSpeed() {
        if (selectedTower == null) return false;

        if (!session.isBetweenWaves()) return false;

        if (!selectedTower.canUpgrade(UpgradeType.ATTACK_SPEED)) return false;

        int cost = selectedTower.getNextUpgradeCost(UpgradeType.ATTACK_SPEED);
        if (cost > session.getCoins()) {
            flashMessage("NO COINS");
            return false;
        }
        return session.upgradeTower(selectedTower, UpgradeType.ATTACK_SPEED);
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

    private void flashMessage(String msg) {
        uiMessage = msg;
        uiMessageUntilMs = System.currentTimeMillis() + UI_MESSAGE_DURATION_MS;
    }

    public String getUiMessage() {
        return (System.currentTimeMillis() < uiMessageUntilMs) ? uiMessage : null;
    }
}
