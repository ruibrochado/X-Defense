package states;

import gui.Button;
import gui.GUI;
import model.Position;
import model.map.MapNumber;
import viewer.Color;
import viewer.menu.OptionsMenuViewer;

import java.io.IOException;

public class OptionsMenuState extends StateWithButtons implements GameState {
    private final OptionsMenuViewer viewer;
    private GUI gui;

    public OptionsMenuState(GUI gui) {
        super(gui);
        this.gui = gui;
        this.viewer = new OptionsMenuViewer(gui);
    }

    @Override
    protected void setupButtons() {
        Button playBtn = new Button(new Position(40, 20), "OPTIONS", () -> {
            GameManager.get().changeState(new PreGameMenuState(gui));
        }, Color.WHITE, Color.BLACK);
        buttonManager.addButton(playBtn);
    }

    @Override
    public void menu() throws IOException {
        viewer.draw();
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