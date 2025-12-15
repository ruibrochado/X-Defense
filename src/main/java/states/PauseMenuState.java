package states;

import gui.Button;
import gui.GUI;
import model.Position;
import model.map.MapNumber;
import viewer.Color;
import viewer.MenuImages;
import viewer.menu.PauseMenuViewer;

import java.io.IOException;

public class PauseMenuState extends StateWithButtons implements GameState {
    private final PauseMenuViewer viewer;
    //private final Navigator navigator;

    public PauseMenuState(GUI gui, Navigator navigator) {
        super(gui, navigator);
        //this.navigator = navigator;
        try {
            this.viewer = new PauseMenuViewer(MenuImages.PAUSE, new Position(0, 0));
        } catch (IOException e) {
            throw new RuntimeException("Error loading final menu image", e);
        }

        //when everything is created/done, initialize buttons
        initButtons();
    }

    @Override
    protected void setupButtons() {
        //resume game -> not working yet
        Button resumegameBtn = new Button(new Position(40, 17), "RESUME GAME", () -> {
            navigator.changeState(new OptionsMenuState(gui, navigator));
        }, Color.WHITE, Color.BLACK);
        buttonManager.addButton(resumegameBtn);

        //restart level -> not working yet
        Button restartlevelBtn = new Button(new Position(40, 20), "RESTART LEVEL", () -> {
            navigator.changeState(new OptionsMenuState(gui, navigator));
        }, Color.WHITE, Color.BLACK);
        buttonManager.addButton(restartlevelBtn);

        //options
        Button optionsBtn = new Button(new Position(40, 23), "OPTIONS", () -> {
            navigator.changeState(new OptionsMenuState(gui, navigator));
        }, Color.WHITE, Color.BLACK);
        buttonManager.addButton(optionsBtn);

        //back to menu
        Button backtomenuBtn = new Button(new Position(40, 26), "BACK TO MENU", () -> {
            navigator.changeState(new MainMenuState(gui, navigator));
        }, Color.WHITE, Color.BLACK);
        buttonManager.addButton(backtomenuBtn);

        //exit game
        Button exitgameBtn = new Button(new Position(40, 29), "EXIT GAME", () -> {
            navigator.quit();
        },Color.WHITE, Color.BLACK);
        buttonManager.addButton(exitgameBtn);
    }

    @Override
    public void menu() throws IOException {
        gui.clear();
        viewer.draw(gui);
        drawButtons();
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
