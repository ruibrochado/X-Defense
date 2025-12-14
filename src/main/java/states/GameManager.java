package states;

import gui.GUI;
import audio.MusicTrack;
import audio.AudioManager;
import model.Position;
import model.map.MapNumber;
import viewer.game.MapViewer;

import java.io.IOException;

public class GameManager implements Navigator {
    private static GameManager gameManager;
    private GUI gui;
    private boolean running = false;
    private GameState gameState;

    //cus dp singleton -> otherwise any class can do new GameManager()
    private GameManager(){}

    public static GameManager get() {
        if (gameManager == null) {
            gameManager = new GameManager();
        }
        return gameManager;
    }

    public void init(GUI gui) {
        this.gui = gui;
        this.running = true;
        AudioManager.PlayMusic(MusicTrack.MUSIC1);
        changeState(new MainMenuState(gui, this));
    }

    public boolean isRunning() {
        return running;
    }

    @Override
    public void quit() {
        stop();
    }

    public void stop() {
        this.running = false;
    }

    public GUI getGui() {
        return gui;
    }

    public GameState getState() {
        return gameState;
    }

    public void changeState(GameState gameState) {
        this.gameState = gameState;
    }

    //warning
    private GameState buildMap(MapNumber mapNumber) throws IOException {
        MapViewer mapViewer = new MapViewer(mapNumber, new Position(0, 0));
        return new MapState(gui, mapViewer, this);
    }

    public void startMap(MapNumber mapNumber) {
        try {
            changeState(buildMap(mapNumber));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
