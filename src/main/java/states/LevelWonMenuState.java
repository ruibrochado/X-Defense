package states;

import gui.Button;
import gui.GUI;
import model.Menus;
import model.Position;
import model.map.MapNumber;
import viewer.Color;
import viewer.menu.GameOverMenuViewer;
import viewer.menu.LevelWonMenuViewer;

import java.io.IOException;

public class LevelWonMenuState extends StateWithButtons implements GameState {
    private final LevelWonMenuViewer viewer;
    private Navigator navigator;

    public LevelWonMenuState(GUI gui, Navigator navigator) {
        super(gui);
        this.navigator = navigator;

        try {
            this.viewer = new LevelWonMenuViewer(Menus.WON, new Position(0, 0));
        }
        catch (IOException e) {
            throw new RuntimeException("Error loading final menu image", e);
        }
    }

    @Override
    protected void setupButtons() {
        Button playBtn = new Button(new Position(40, 21), "NEXT MAP", () -> {
            navigator.changeState(new ChooseMapMenuState(gui, navigator));
        }, Color.WHITE, Color.BLACK);
        buttonManager.addButton(playBtn);

        Button quitBtn = new Button(new Position(42, 24), "QUIT", () -> {
            navigator.quit();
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
