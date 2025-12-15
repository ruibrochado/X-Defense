package states;

import gui.Button;
import gui.GUI;
import model.Position;
import model.map.MapNumber;
import viewer.Color;
import viewer.menu.PreGameMenuViewer;

import java.io.IOException;

public class PreGameMenuState extends StateWithButtons implements GameState {
    private final PreGameMenuViewer viewer;
    //private GUI gui;
    //private Navigator navigator;

    public PreGameMenuState(GUI gui, Navigator navigator) {
        super(gui, navigator);
        //this.gui = gui;
        //this.navigator = navigator;
        this.viewer = new PreGameMenuViewer(gui);

        //when everything is created/done, initialize buttons
        initButtons();
    }

    @Override
    protected void setupButtons() {
        Button startBtn = new Button(new Position(40, 25), "CHOOSE MENU", () -> {
            navigator.changeState(new ChooseMapMenuState(gui, navigator));
        }, Color.WHITE, Color.BLACK);
        buttonManager.addButton(startBtn);
    }

    @Override
    public void menu() throws IOException {
        gui.clear();
        viewer.draw();
        buttonManager.drawButtons(gui);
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
