package states;

import gui.Button;
import gui.GUI;
import audio.AudioManager;
import model.Position;
import model.map.MapNumber;
import viewer.Color;
import viewer.MenuImages;
import viewer.menu.OptionsMenuViewer;

import java.io.IOException;

public class OptionsMenuState extends StateWithButtons implements GameState {
    private final OptionsMenuViewer viewer;
    private int volume;
    //private Navigator navigator;

    public OptionsMenuState(GUI gui, Navigator navigator) {
        super(gui, navigator);
        //this.navigator = navigator;

        try {
            this.viewer = new OptionsMenuViewer(MenuImages.OPTIONS, new Position(0, 0));
        }
        catch (IOException e) {
            throw new RuntimeException("Error loading final menu image", e);
        }

        this.volume = AudioManager.getVolume();
        //when everything is created/done, initialize buttons
        initButtons();
    }

    @Override
    protected void setupButtons() {
        //back -> not working yet
        Button backBtn = new Button(new Position(43, 29), "BACK", () -> {
            navigator.quit();
        }, Color.WHITE, Color.BLACK);
        buttonManager.addButton(backBtn);

        //volume down
        Button volumedownBtn = new Button(new Position(35, 22), "-", () -> {
            setVolume(volume - 1);
        }, Color.WHITE, Color.BLACK);
        buttonManager.addButton(volumedownBtn);

        //volume up
        Button volumeupBtn = new Button(new Position(54, 22), "+", () -> {
            setVolume(volume + 1);
        }, Color.WHITE, Color.BLACK);
        buttonManager.addButton(volumeupBtn);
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
        //temporary implementation
        switch (action) {
            //case LEFTVOLUME -> setVolume(volume - 1);
            //case RIGHTVOLUME -> setVolume(volume + 1);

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