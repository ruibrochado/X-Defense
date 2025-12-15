package viewer.game;

import gui.GUI;
import model.Position;
import viewer.Color;

import java.io.IOException;

public class HudViewer {
    private static final Position WAVE_LABEL_POS = new Position(75, 1);
    private static final Position WAVE_VALUE_POS = new Position(75, 3);
    private static final Position HEART_POS     = new Position(82, 1);
    private static final Position HP_VALUE_POS  = new Position(84, 1);
    private static final Position COIN_POS      = new Position(82, 3);
    private static final Position COIN_VALUE_POS= new Position(84, 3);
    private final SpriteViewer coinViewer;

    public HudViewer() throws IOException {
        this.coinViewer = new SpriteViewer("coin/coin.png", COIN_POS);
    }

    public void draw(GUI gui, int wave, int hp, int coins) {
        // Wave
        gui.drawText(WAVE_LABEL_POS, "WAVE", Color.WHITE, Color.BLACK);
        gui.drawText(WAVE_VALUE_POS, String.valueOf(wave) + "/3", Color.WHITE, Color.BLACK);

        // Vida
        gui.drawText(HEART_POS, "❤", Color.RED, Color.BLACK);
        gui.drawText(HP_VALUE_POS, String.valueOf(hp), Color.WHITE, Color.BLACK);

        // Coins
        coinViewer.draw(gui);
        gui.drawText(COIN_VALUE_POS, String.valueOf(coins), Color.WHITE, Color.BLACK);
    }
}
