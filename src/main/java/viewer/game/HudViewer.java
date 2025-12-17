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
    private static final Position Tower_Pos = new Position(78, 5);
    private static final Position Tower_Close_Pos = new Position(78, 9);
    private static final Position Tower_Long_Pos = new Position(78, 13);
    private static final Position Tower_Aoe_Pos = new Position(78, 17);
    private final SpriteViewer coinViewer;
    private final SpriteViewer healthViewer;

    public HudViewer() throws IOException {
        this.coinViewer = new SpriteViewer("hud/coin.png", COIN_POS);
        this.healthViewer = new SpriteViewer("hud/health.png", HEART_POS);
    }

    public void draw(GUI gui, int wave,int totalWaves, int hp, int coins, int closeCost, int longCost, int aoeCost) {
        //wave
        gui.drawText(WAVE_LABEL_POS, "WAVE", Color.WHITE, Color.BLACK);
        gui.drawText(WAVE_VALUE_POS, wave + "/" + totalWaves, Color.WHITE, Color.BLACK);

        //Towers

        gui.drawText(Tower_Pos, "Towers", Color.WHITE, Color.BLACK);
        gui.drawText(Tower_Close_Pos, "Cost: " + closeCost, Color.WHITE, Color.BLACK);
        gui.drawText(Tower_Long_Pos, "Cost: " + longCost, Color.WHITE, Color.BLACK);
        gui.drawText(Tower_Aoe_Pos, "Cost: " + aoeCost, Color.WHITE, Color.BLACK);

        //health
        healthViewer.draw(gui);
        gui.drawText(HP_VALUE_POS, String.valueOf(hp), Color.WHITE, Color.BLACK);

        //coins
        coinViewer.draw(gui);
        gui.drawText(COIN_VALUE_POS, String.valueOf(coins), Color.WHITE, Color.BLACK);

        //gui.drawText(new Position(75, 5), "--------------", Color.WHITE, Color.BLACK);
    }
}
