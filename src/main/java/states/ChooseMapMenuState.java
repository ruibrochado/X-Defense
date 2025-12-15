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
    //private GUI gui;
    //private Navigator navigator;

    public ChooseMapMenuState(GUI gui, Navigator navigator) {
        super(gui, navigator);
        //this.gui = gui;
        //this.navigator = navigator;
        this.viewer = new ChooseMapMenuViewer(gui);

        //when everything is created/done, initialize buttons
        initButtons();
    }

    @Override
    protected void setupButtons() {
        Button map1Btn = new Button(new Position(40, 15), "MAP 1 (EASY)", () -> {
            navigator.startMap(MapNumber.MAP1);
        }, Color.WHITE, Color.BLACK);
        buttonManager.addButton(map1Btn);

        Button map2Btn = new Button(new Position(40, 18), "MAP 2 (MEDIUM)", () -> {
            navigator.startMap(MapNumber.MAP2);
        }, Color.WHITE, Color.BLACK);
        buttonManager.addButton(map2Btn);

        Button map3Btn = new Button(new Position(40, 21), "MAP 3 (HARD)", () -> {
            navigator.startMap(MapNumber.MAP3);
        }, Color.WHITE, Color.BLACK);
        buttonManager.addButton(map3Btn);
    }


    @Override
    public void menu() throws IOException {
        gui.clear();
        viewer.draw();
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
