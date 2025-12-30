package com.aor.towerdefense.controller;

import com.aor.towerdefense.model.GameSession;
import com.aor.towerdefense.model.Position;
import com.aor.towerdefense.model.tower.Tower;
import com.aor.towerdefense.model.tower.TowerType;
import com.aor.towerdefense.model.tower.upgrade.UpgradeType;

public class MapController {
    private static final long INVALID_FLASH_DURATION_MS = 600;
    private static final long BLINK_PERIOD_MS = 120;
    private static final long UI_MESSAGE_DURATION_MS = 1200;
    private final GameSession session;
    private TowerType placingType = null;
    private Position preview = null;
    private Tower selectedTower = null;
    private long invalidFlashUntilMs = 0;
    private String uiMessage = null;
    private long uiMessageUntilMs = 0;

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

    public TowerType getPlacingType() {
        return placingType;
    }

    public Position getPreview() {
        return preview;
    }

    public Tower getSelectedTower() {
        return selectedTower;
    }

    public boolean shouldShowUpgrades() {
        return selectedTower != null && session.isBetweenWaves();
    }

    public void onMapClick(Position p, long nowMS) {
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
                selectedTower = null; // assures you can't select more than one tower type at a time
            } else {
                invalidFlashUntilMs = nowMS + INVALID_FLASH_DURATION_MS;

                if (session.getCoins() < placingType.getCost()) {
                    flashMessage("NO COINS", nowMS);
                } else {
                    flashMessage("INVALID", nowMS);
                }
            }
            return;
        }
        selectedTower = session.getTowerAt(p);
    }

    public void upgradeSelected(UpgradeType type, long nowMS) {
        if (selectedTower == null) return;
        if (!session.isBetweenWaves()) return;
        if (!selectedTower.canUpgrade(type)) return;

        int cost = selectedTower.getNextUpgradeCost(type);
        if (cost > session.getCoins()) {
            flashMessage("NO COINS", nowMS);
            return;
        }

        session.upgradeTower(selectedTower, type);
    }

    public void upgradeSelectedDamage(long nowMS) {
        upgradeSelected(UpgradeType.DAMAGE, nowMS);
    }

    public void upgradeSelectedAttackSpeed(long nowMS) {
        upgradeSelected(UpgradeType.ATTACK_SPEED, nowMS);
    }

    public boolean isInvalidFlashActive(long nowMS) {
        return nowMS < invalidFlashUntilMs;
    }

    public boolean isInvalidBlinkOn(long nowMS) {
        if (!isInvalidFlashActive(nowMS)) return false;
        long phase = (nowMS / BLINK_PERIOD_MS) % 2;
        return phase == 0;
    }

    public void startWave() {
        session.startNextWave();
    }

    private void flashMessage(String msg, long nowMS) {
        uiMessage = msg;
        uiMessageUntilMs = nowMS + UI_MESSAGE_DURATION_MS;
    }

    public String getUiMessage(long nowMS) {
        return (nowMS < uiMessageUntilMs) ? uiMessage : null;
    }
}
