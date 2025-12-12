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
        Button changemapBtn = new Button(new Position(40, 20), "CHANGE MAP", () -> {
            GameManager.get().changeState(new ChooseMapMenuState(gui));
        }, Color.WHITE, Color.BLACK);
        buttonManager.addButton(changemapBtn);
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