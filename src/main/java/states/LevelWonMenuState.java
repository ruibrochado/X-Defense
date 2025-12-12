package states;

import gui.Button;
import gui.GUI;
import model.Position;
import model.map.MapNumber;
import viewer.Color;
import viewer.menu.LevelWonMenuViewer;

import java.io.IOException;

public class LevelWonMenuState extends StateWithButtons implements GameState {
    private final LevelWonMenuViewer viewer;
    private GUI gui;

    public LevelWonMenuState(GUI gui) {
        super(gui);
        this.gui = gui;
        this.viewer = new LevelWonMenuViewer(gui);
    }

    @Override
    protected void setupButtons() {
        Button changemapBtn = new Button(new Position(40, 20), "NEXT MAP", () -> {
            GameManager.get().changeState(new ChooseMapMenuState(gui));
        }, Color.WHITE, Color.BLACK);
        buttonManager.addButton(changemapBtn);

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
            case WON -> gameManager.changeState(new OptionsMenuState(gui));
            case PREGAME-> gameManager.changeState(new PreGameMenuState(gui));
            case GAMEOVER -> gameManager.changeState(new GameOverMenuState(gui));
            default -> {
            }
        }
    }
}
