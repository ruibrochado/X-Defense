package com.aor.towerdefense.model;

public record FrameResult(int coinsEarned, int damageToBase, boolean baseDestroyed, boolean victory) {

    public static FrameResult none() {
        return new FrameResult(0, 0, false, false);
    }
}
