package states;

import gui.GUI;
import model.Music;
import model.AudioManager;
import model.Position;
import model.map.MapNumber;
import viewer.game.MapViewer;

import java.io.IOException;

public class GameManager {
    private static GameManager gameManager;
    private GUI gui;
    private boolean running = false;
    private GameState gameState;

    public static GameManager get(){
        if (gameManager == null){
            gameManager = new GameManager();
        }
        return gameManager;
    }

    public void init(GUI gui){
        this.gui = gui;
        this.running = true;
        AudioManager.PlayMusic(Music.MUSIC1);
        this.gameState = new MainMenuState(gui);
    }

    public boolean isRunning(){
        return running;
    }

    public void stop(){
        this.running = false;
    }

    public GUI getGui(){
        return gui;
    }

    public GameState getState(){
        return gameState;
    }

    public void changeState(GameState gameState){
        this.gameState = gameState;
    }

    public void startMap(MapNumber mapNumber) {
        try {
            MapViewer mapViewer = new MapViewer(mapNumber, new Position(0, 0));
            changeState(new MapState(gui, mapViewer));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
