package states;

import gui.Button;
import gui.GUI;
import model.Menus;
import model.Position;
import model.map.MapNumber;
import viewer.Color;
import viewer.menu.LevelWonMenuViewer;
import viewer.menu.PauseMenuViewer;

import java.io.IOException;

public class PauseMenuState extends StateWithButtons implements GameState {
    private final PauseMenuViewer viewer;

    public PauseMenuState(GUI gui) {
        super(gui);
        try {
            this.viewer = new PauseMenuViewer(Menus.PAUSE, new Position(0, 0));
        } catch (IOException e) {
            throw new RuntimeException("Error loading final menu image", e);
        }
    }

    @Override
    protected void setupButtons() {
        //resume game -> not working yet
        Button resumegameBtn = new Button(new Position(40, 17), "RESUME GAME", () -> {
            GameManager.get().changeState(new OptionsMenuState(gui));
        }, Color.WHITE, Color.BLACK);
        buttonManager.addButton(resumegameBtn);

        //restart level -> not working yet
        Button restartlevelBtn = new Button(new Position(40, 20), "RESTART LEVEL", () -> {
            GameManager.get().changeState(new OptionsMenuState(gui));
        }, Color.WHITE, Color.BLACK);
        buttonManager.addButton(restartlevelBtn);

        //options
        Button optionsBtn = new Button(new Position(40, 23), "OPTIONS", () -> {
            GameManager.get().changeState(new OptionsMenuState(gui));
        }, Color.WHITE, Color.BLACK);
        buttonManager.addButton(optionsBtn);

        //back to menu
        Button backtomenuBtn = new Button(new Position(40, 26), "BACK TO MENU", () -> {
            GameManager.get().changeState(new MainMenuState(gui));
        }, Color.WHITE, Color.BLACK);
        buttonManager.addButton(backtomenuBtn);

        //exit game
        Button exitgameBtn = new Button(new Position(40, 29), "EXIT GAME", () -> {
            GameManager.get().stop();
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
        GameManager gameManager = GameManager.get();

        //temporary implementation
        switch (action) {
            case QUIT -> gameManager.stop();
            case PLAY -> gameManager.startMap(MapNumber.MAP1);
            case PAUSE  -> gameManager.changeState(new PauseMenuState(gui));
            case OPTIONS -> gameManager.changeState(new OptionsMenuState(gui));
            case PREGAME-> gameManager.changeState(new PreGameMenuState(gui));
            case GAMEOVER -> gameManager.changeState(new GameOverMenuState(gui));
            case WON -> gameManager.changeState(new LevelWonMenuState(gui));
            default -> {
            }
        }
    }
}
