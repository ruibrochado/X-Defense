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
    private GUI gui;

    public MainMenuState(GUI gui) {
        super(gui);
        this.gui = gui;
        this.viewer = new MainMenuViewer(gui);
    }

    @Override
    protected void setupButtons() {
        Button playBtn = new Button(new Position(40, 20), "PLAY", () -> {
            GameManager.get().changeState(new PreGameMenuState(gui));
        },Color.WHITE, Color.BLACK);
        buttonManager.addButton(playBtn);

        Button optionsBtn = new Button(new Position(40, 25), "OPTIONS", () -> {
            GameManager.get().changeState(new OptionsMenuState(gui));
        },Color.WHITE, Color.BLACK);
        buttonManager.addButton(optionsBtn);

        Button quitBtn = new Button(new Position(40, 30), "QUIT", () -> {
            GameManager.get().stop();
        },Color.WHITE, Color.BLACK);
        buttonManager.addButton(quitBtn);
    }

    @Override
    public void menu() throws IOException {
        viewer.draw();
        buttonManager.drawButtons(gui);
        gui.refresh();
    }

    @Override
    public void keyPressed(GUI.ACTION action) {
        GameManager gameManager = GameManager.get();

        //temporary implementation
        switch (action) {
            case QUIT -> gameManager.stop();
            case PLAY -> gameManager.startMap(MapNumber.MAP1);
            case PAUSE  -> gameManager.changeState(new PauseMenuState(gui));
            case OPTIONS -> gameManager.changeState(new OptionsMenuState(gui));
            case PREGAME-> gameManager.changeState(new PreGameMenuState(gui));
            case GAMEOVER -> gameManager.changeState(new GameOverMenuState(gui));
            default -> {
            }
        }
    }
}
