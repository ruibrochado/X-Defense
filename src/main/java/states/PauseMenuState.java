package states;

import gui.Button;
import gui.GUI;
import gui.MouseClickListener;
import model.Position;
import model.map.MapNumber;
import viewer.Color;
import viewer.MenuImages;
import viewer.menu.PauseMenuViewer;

import java.io.IOException;

public class PauseMenuState extends StateWithButtons implements MouseClickListener {
    private final PauseMenuViewer viewer;

    public PauseMenuState(GUI gui, Navigator navigator) {
        super(gui, navigator);

        try {
            this.viewer = new PauseMenuViewer(MenuImages.PAUSE, new Position(0, 0));
        } catch (IOException e) {
            throw new RuntimeException("Error loading final menu image", e);
        }

        //when everything is created/done, initialize buttons
        initButtons();
    }

    @Override
    protected void setupButtons() {
        //resume game
        Button resumegameBtn = new Button(new Position(40, 18), "RESUME LEVEL", () -> {
            navigator.popState();
        }, Color.WHITE, Color.BLACK);
        buttonManager.addButton(resumegameBtn);

        //change map
        Button changemapBtn = new Button(new Position(40, 21), "RESTART/CHANGE MAP", () -> {
            navigator.changeState(new ChooseMapMenuState(gui, navigator));
        }, Color.WHITE, Color.BLACK);
        buttonManager.addButton(changemapBtn);

        //options
        Button optionsBtn = new Button(new Position(40, 24), "OPTIONS", () -> {
            navigator.pushState(new OptionsMenuState(gui, navigator));
        }, Color.WHITE, Color.BLACK);
        buttonManager.addButton(optionsBtn);

        //exit game
        Button exitgameBtn = new Button(new Position(40, 27), "EXIT GAME", () -> {
            navigator.quit();
        },Color.WHITE, Color.BLACK);
        buttonManager.addButton(exitgameBtn);
    }

    @Override
    protected void drawBackground() throws IOException {
        viewer.draw(gui);
    }

    /*
    @Override
    public void onMouseClick(Position mousePosition) {
        handleButtonsClick(mousePosition);
    }
    */

    @Override
    public void keyPressed(GUI.ACTION action) {

        //temporary implementation
        switch (action) {
            case QUIT -> navigator.quit();
            case PLAY -> navigator.startMap(MapNumber.MAP1);
            case PAUSE  -> navigator.popState();
            case OPTIONS -> navigator.pushState(new OptionsMenuState(gui, navigator));
            case PREGAME-> navigator.changeState(new PreGameMenuState(gui, navigator));
            case GAMEOVER -> navigator.changeState(new GameOverMenuState(gui, navigator));
            case WON -> navigator.changeState(new LevelWonMenuState(gui, navigator));
            default -> {
            }
        }
    }
}
