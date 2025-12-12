package states;

import gui.Button;
import gui.GUI;
import model.Position;
import model.map.MapNumber;
import viewer.Color;
import viewer.menu.PauseMenuViewer;

import java.io.IOException;

public class PauseMenuState extends StateWithButtons implements GameState {
    private final PauseMenuViewer viewer;
    private GUI gui;

    public PauseMenuState(GUI gui) {
        super(gui);
        this.gui = gui;
        this.viewer = new PauseMenuViewer(gui);
    }

    @Override
    protected void setupButtons() {
        Button playBtn = new Button(new Position(40, 20), "OPTIONS", () -> {
            GameManager.get().changeState(new OptionsMenuState(gui));
        }, Color.WHITE, Color.BLACK);
        buttonManager.addButton(playBtn);

        Button quitBtn = new Button(new Position(40, 23), "QUIT", () -> {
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
            case WON -> gameManager.changeState(new LevelWonMenuState(gui));
            default -> {
            }
        }
    }
}
