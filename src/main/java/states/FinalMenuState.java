package states;

import audio.AudioService;
import gui.Button;
import gui.GUI;
import model.Position;
import model.map.MapNumber;
import viewer.Color;
import viewer.MenuImages;
import viewer.menu.FinalMenuViewer;

import java.io.IOException;

public class FinalMenuState extends StateWithButtons {
    private final FinalMenuViewer finalmenuviewer;

    public FinalMenuState(GUI gui, Navigator navigator, AudioService audio) {
        super(gui, navigator,audio);

        try {
            this.finalmenuviewer = new FinalMenuViewer(MenuImages.FINAL, new Position(0, 0));
        }
        catch (IOException e) {
            throw new RuntimeException("Error loading final menu image", e);
        }

        //when everything is created/done, initialize buttons
        initButtons();
    }

    @Override
    protected void setupButtons() {
        Button tryAgainBtn = new Button(new Position(40, 29), "TRY AGAIN", () -> {
            navigator.resetCampaign();
            navigator.changeState(new ChooseMapMenuState(gui, navigator, audio));
        }, Color.WHITE, Color.BLUE1);
        buttonManager.addButton(tryAgainBtn);

        Button quitBtn = new Button(new Position(42, 31), "QUIT", () -> {
            navigator.quit();
        }, Color.WHITE, Color.BLUE1);
        buttonManager.addButton(quitBtn);
    }

    @Override
    protected void drawBackground() throws IOException {
        finalmenuviewer.draw(gui);
    }

    @Override
    public void keyPressed(GUI.ACTION action) {

        //temporary implementation
        switch (action) {
            default -> {
            }
        }
    }
}
