package states;

import gui.Button;
import gui.GUI;
import model.Menus;
import model.Position;
import model.map.MapNumber;
import viewer.Color;
import viewer.menu.FinalMenuViewer;

import java.io.IOException;

public class FinalMenuState extends StateWithButtons implements GameState {
    private final FinalMenuViewer finalmenuviewer;
    //private GUI gui;

    public FinalMenuState(GUI gui) {
        super(gui);
        try {
            this.finalmenuviewer = new FinalMenuViewer(Menus.FINAL, new Position(0, 0));
        } catch (IOException e) {
            throw new RuntimeException("Error loading final menu image", e);
        }
    }

    @Override
    protected void setupButtons() {
        Button tryAgainBtn = new Button(new Position(40, 29), "TRY AGAIN", () -> {
            GameManager.get().changeState(new ChooseMapMenuState(gui));
        }, Color.WHITE, Color.BLUE1);
        buttonManager.addButton(tryAgainBtn);

        Button quitBtn = new Button(new Position(42, 31), "QUIT", () -> {
            GameManager.get().stop();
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
        GameManager gameManager = GameManager.get();

        switch (action) {
            //temporary implementation
            case QUIT -> gameManager.stop();
            case PLAY -> gameManager.startMap(MapNumber.MAP1);
            case PAUSE -> gameManager.changeState(new PauseMenuState(gui));
            case OPTIONS -> gameManager.changeState(new OptionsMenuState(gui));
            case PREGAME -> gameManager.changeState(new PreGameMenuState(gui));
            case GAMEOVER -> gameManager.changeState(new GameOverMenuState(gui));
            case FINAL -> gameManager.changeState(new FinalMenuState(gui));
            case WON -> gameManager.changeState(new LevelWonMenuState(gui));
        }
    }
}
