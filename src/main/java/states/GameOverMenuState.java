package states;

import gui.Button;
import gui.GUI;
import model.Menus;
import model.Position;
import model.map.MapNumber;
import viewer.Color;
import viewer.menu.FinalMenuViewer;
import viewer.menu.GameOverMenuViewer;

import java.io.IOException;

public class GameOverMenuState extends StateWithButtons implements GameState {
    private final GameOverMenuViewer viewer;
    //private GUI gui;

    public GameOverMenuState(GUI gui) {
        super(gui);
        try {
            this.viewer = new GameOverMenuViewer(Menus.GAMEOVER, new Position(0, 0));
        } catch (IOException e) {
            throw new RuntimeException("Error loading final menu image", e);
        }
    }

    @Override
    protected void setupButtons() {
        Button playBtn = new Button(new Position(40, 21), "PLAY AGAIN", () -> {
            GameManager.get().changeState(new ChooseMapMenuState(gui));
        }, Color.WHITE, Color.BLACK);
        buttonManager.addButton(playBtn);

        Button quitBtn = new Button(new Position(43, 24), "QUIT", () -> {
            GameManager.get().stop();
        },Color.WHITE, Color.BLACK);
        buttonManager.addButton(quitBtn);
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
            default -> {
            }
        }
    }
}
