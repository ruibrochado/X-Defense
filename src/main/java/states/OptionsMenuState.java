package states;

import gui.Button;
import gui.GUI;
import model.AudioManager;
import model.Menus;
import model.Position;
import model.map.MapNumber;
import viewer.Color;
import viewer.menu.OptionsMenuViewer;
import viewer.menu.PauseMenuViewer;

import javax.swing.*;
import java.io.IOException;

public class OptionsMenuState extends StateWithButtons implements GameState {
    private final OptionsMenuViewer viewer;
    private int volume;
    private static final int STEP=1;
    private Navigator navigator;

    public OptionsMenuState(GUI gui, Navigator navigator) {
        super(gui);
        this.navigator = navigator;

        try {
            this.viewer = new OptionsMenuViewer(Menus.OPTIONS, new Position(0, 0));
        }
        catch (IOException e) {
            throw new RuntimeException("Error loading final menu image", e);
        }

        this.volume = AudioManager.getVolume();
    }

    @Override
    protected void setupButtons() {
        //back -> not working yet
        Button backBtn = new Button(new Position(43, 29), "BACK", () -> {
            GameManager.get().stop();
        },Color.WHITE, Color.BLACK);
        buttonManager.addButton(backBtn);
    }

    @Override
    public void menu() throws IOException {
        gui.clear();
        viewer.draw(gui);
        viewer.drawVolumeBar(gui, volume);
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

    private void setVolume(int newVolume){
        volume = Math.max(0, Math.min(100, newVolume));
        AudioManager.setVolume(volume);
    }
}