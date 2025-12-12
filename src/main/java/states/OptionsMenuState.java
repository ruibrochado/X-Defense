package states;

import gui.Button;
import gui.GUI;
import model.Menus;
import model.Position;
import model.map.MapNumber;
import viewer.Color;
import viewer.menu.OptionsMenuViewer;
import viewer.menu.PauseMenuViewer;

import java.io.IOException;

public class OptionsMenuState extends StateWithButtons implements GameState {
    private final OptionsMenuViewer viewer;

    public OptionsMenuState(GUI gui) {
        super(gui);
        try {
            this.viewer = new OptionsMenuViewer(Menus.OPTIONS, new Position(0, 0));
        } catch (IOException e) {
            throw new RuntimeException("Error loading final menu image", e);
        }
    }

    @Override
    protected void setupButtons() {
        //back -> not working yet
        Button backBtn = new Button(new Position(42, 29), "BACK", () -> {
            GameManager.get().stop();
        },Color.WHITE, Color.BLACK);
        buttonManager.addButton(backBtn);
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