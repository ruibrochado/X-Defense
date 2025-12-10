package states;

import gui.Button;
import gui.GUI;
import model.Position;
import model.map.MapNumber;
import viewer.Color;
import viewer.menu.ChooseMapMenuViewer;

import java.io.IOException;

public class ChooseMapMenuState extends StateWithButtons implements GameState {
    private final ChooseMapMenuViewer viewer;
    private GUI gui;

    public ChooseMapMenuState(GUI gui) {
        super(gui);
        this.gui = gui;
        this.viewer = new ChooseMapMenuViewer(gui);
    }

    @Override
    protected void setupButtons() {
        Button map1Btn = new Button(new Position(40, 15), "MAP 1 (EASY)", () -> {
            GameManager.get().startMap(MapNumber.MAP1);
        }, Color.WHITE, Color.BLACK);
        buttonManager.addButton(map1Btn);

        Button map2Btn = new Button(new Position(40, 18), "MAP 2 (MEDIUM)", () -> {
            GameManager.get().startMap(MapNumber.MAP2);
        }, Color.WHITE, Color.BLACK);
        buttonManager.addButton(map2Btn);

        Button map3Btn = new Button(new Position(40, 21), "MAP 3 (HARD)", () -> {
            GameManager.get().startMap(MapNumber.MAP3);
        }, Color.WHITE, Color.BLACK);
        buttonManager.addButton(map3Btn);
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
