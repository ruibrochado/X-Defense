import gui.GUI;
import audio.AudioManager;
import audio.MusicTrack;
import model.Position;
import states.*;
import model.map.MapNumber;
import viewer.game.MapViewer;

import java.io.IOException;

public class Game {
    private final GUI gui;
    private boolean running = true;
    //private final MapViewer mapviewer;

    public Game(GUI gui) throws IOException {
        this.gui = gui;
        //this.mapviewer = new MapViewer(MapNumber.MAP1, new Position(0, 0));

        GameManager.get().init(gui);
        AudioManager.PlayMusic(MusicTrack.MUSIC1);
    }

    public void run() throws IOException {
        GameManager gamemanager = GameManager.get();

        int fps = 60;
        int frameTime = 1000 / fps;

        while (running) { try {
            long startTime = System.currentTimeMillis();
            GameState state = gamemanager.getState();
            if (state == null) break;

            state.step(startTime);

            state.render();

            GUI.ACTION action = gui.getNextAction();
            state.keyPressed(action);

            if (gamemanager.quitRequest()) {
                running = false;
            }

            long elapsedTime = System.currentTimeMillis() - startTime;
            long sleepTime = frameTime - elapsedTime;

            try {
                if (sleepTime > 0) Thread.sleep(sleepTime);
            } catch (InterruptedException ignored) {
            }
        }
        //ajudar no debug
            catch (Exception e){
            System.err.println("CRASH DETECTED:");
            e.printStackTrace();
            running = false;
            }
        }
        gui.close();
    }
}