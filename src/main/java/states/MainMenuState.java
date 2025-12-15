package states;

import gui.Button;
import gui.GUI;
import model.Position;
import model.map.MapNumber;
import viewer.Color;
import viewer.menu.MainMenuViewer;

import java.io.IOException;

public class MainMenuState extends StateWithButtons implements GameState {
    private final MainMenuViewer viewer;
    //private GUI gui;
    //private final Navigator navigator;

    public MainMenuState(GUI gui, Navigator navigator) {
        super(gui, navigator);
        //this.gui = gui;
        //this.navigator = navigator;
        this.viewer = new MainMenuViewer(gui);

        //when everything is created/done, initialize buttons
        initButtons();
    }

    @Override
    protected void setupButtons() {
        Button playBtn = new Button(new Position(40, 20), "PLAY", () -> {
            navigator.changeState(new PreGameMenuState(gui, navigator));
        },Color.WHITE, Color.BLACK);
        buttonManager.addButton(playBtn);

        Button optionsBtn = new Button(new Position(40, 24), "OPTIONS", () -> {
            navigator.changeState(new OptionsMenuState(gui, navigator));
        },Color.WHITE, Color.BLACK);
        buttonManager.addButton(optionsBtn);

        Button quitBtn = new Button(new Position(40, 28), "EXIT GAME", () -> {
            navigator.quit();
        },Color.WHITE, Color.BLACK);
        buttonManager.addButton(quitBtn);
    }

    @Override
    public void menu() throws IOException {
        gui.clear();
        viewer.draw();
        buttonManager.drawButtons(gui);
        gui.refresh();
    }

    @Override
    public void keyPressed(GUI.ACTION action) {
        //GameManager gameManager = GameManager.get();

        //temporary implementation
        switch (action) {
            case QUIT -> navigator.quit();
            case PLAY -> navigator.startMap(MapNumber.MAP1);
            case PAUSE  -> navigator.changeState(new PauseMenuState(gui, navigator));
            case OPTIONS -> navigator.changeState(new OptionsMenuState(gui, navigator));
            case PREGAME-> navigator.changeState(new PreGameMenuState(gui, navigator));
            case GAMEOVER -> navigator.changeState(new GameOverMenuState(gui, navigator));
            case WON -> navigator.changeState(new LevelWonMenuState(gui, navigator));
            default -> {
            }
        }
    }
}
