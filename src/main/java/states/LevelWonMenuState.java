package states;

import audio.AudioService;
import gui.Button;
import gui.GUI;
import model.Position;
import model.map.MapNumber;
import viewer.Color;
import viewer.MenuImages;
import viewer.menu.LevelWonMenuViewer;

import java.io.IOException;

public class LevelWonMenuState extends StateWithButtons {
    private final LevelWonMenuViewer viewer;

    public LevelWonMenuState(GUI gui, Navigator navigator, AudioService audio) {
        super(gui, navigator, audio);

        try {
            this.viewer = new LevelWonMenuViewer(MenuImages.WON, new Position(0, 0));
        }
        catch (IOException e) {
            throw new RuntimeException("Error loading final menu image", e);
        }

        //when everything is created/done, initialize buttons
        initButtons();
    }

    @Override
    protected void setupButtons() {
        Button playBtn = new Button(new Position(40, 21), "NEXT MAP", () -> {
            navigator.changeState(new ChooseMapMenuState(gui, navigator, audio));
        }, Color.WHITE, Color.BLACK);
        buttonManager.addButton(playBtn);

        Button quitBtn = new Button(new Position(42, 24), "QUIT", () -> {
            navigator.quit();
        },Color.WHITE, Color.BLACK);
        buttonManager.addButton(quitBtn);
    }

    @Override
    protected void drawBackground() throws IOException {
        viewer.draw(gui);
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
