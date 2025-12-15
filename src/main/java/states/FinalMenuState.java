package states;

import gui.Button;
import gui.GUI;
import model.Position;
import model.map.MapNumber;
import viewer.Color;
import viewer.MenuImages;
import viewer.menu.FinalMenuViewer;

import java.io.IOException;

public class FinalMenuState extends StateWithButtons implements GameState {
    private final FinalMenuViewer finalmenuviewer;
    //private GUI gui;
    private Navigator navigator;

    public FinalMenuState(GUI gui, Navigator navigator) {
        super(gui, navigator);
        //this.navigator = navigator;

        try {
            this.finalmenuviewer = new FinalMenuViewer(MenuImages.FINAL, new Position(0, 0));
        }
        catch (IOException e) {
            throw new RuntimeException("Error loading final menu image", e);
        }

        //when everything is created/done, initialize buttons
        initButtons();
    }

    @Override
    protected void setupButtons() {
        Button tryAgainBtn = new Button(new Position(40, 29), "TRY AGAIN", () -> {
            navigator.changeState(new ChooseMapMenuState(gui, navigator));
        }, Color.WHITE, Color.BLUE1);
        buttonManager.addButton(tryAgainBtn);

        Button quitBtn = new Button(new Position(42, 31), "QUIT", () -> {
            navigator.quit();
        }, Color.WHITE, Color.BLUE1);
        buttonManager.addButton(quitBtn);
    }

    @Override
    public void menu() throws IOException {
        gui.clear();
        finalmenuviewer.draw(gui);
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
