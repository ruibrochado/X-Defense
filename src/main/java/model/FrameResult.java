package model;

public class FrameResult {
    public final int coinsEarned;
    public final int damageToBase;
    public final boolean baseDestroyed;
    public final boolean victory;

    public FrameResult(int coinsEarned, int damageToBase, boolean baseDestroyed, boolean victory) {
        this.coinsEarned = coinsEarned;
        this.damageToBase = damageToBase;
        this.baseDestroyed = baseDestroyed;
        this.victory = victory;
    }

    public static FrameResult none() {
        return new FrameResult(0, 0, false, false);
    }
}
