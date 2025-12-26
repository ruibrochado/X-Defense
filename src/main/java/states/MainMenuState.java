package states;

import audio.AudioService;
import gui.Button;
import gui.GUI;
import model.Position;
import model.map.MapNumber;
import viewer.Color;
import viewer.menu.MainMenuViewer;

import java.io.IOException;

public class MainMenuState extends StateWithButtons {
    private final MainMenuViewer viewer;

    public MainMenuState(GUI gui, Navigator navigator, AudioService audio) {
        super(gui, navigator, audio);
        this.viewer = new MainMenuViewer(gui);

        //when everything is created/done, initialize buttons
        initButtons();
    }

    @Override
    protected void setupButtons() {
        Button playBtn = new Button(new Position(40, 20), "PLAY", () -> {
            navigator.changeState(new PreGameMenuState(gui, navigator, audio));
        },Color.WHITE, Color.BLACK);
        buttonManager.addButton(playBtn);

        Button optionsBtn = new Button(new Position(40, 24), "OPTIONS", () -> {
            navigator.pushState(new OptionsMenuState(gui, navigator, audio));
        },Color.WHITE, Color.BLACK);
        buttonManager.addButton(optionsBtn);

        Button quitBtn = new Button(new Position(40, 28), "EXIT GAME", () -> {
            navigator.quit();
        },Color.WHITE, Color.BLACK);
        buttonManager.addButton(quitBtn);
    }

    @Override
    protected void drawBackground() throws IOException {
        viewer.draw();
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
