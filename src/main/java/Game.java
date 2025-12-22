import gui.GUI;
import audio.AudioManager;
import states.*;

import java.io.IOException;

public class Game {
    private final GUI gui;
    private boolean running = true;

    public Game(GUI gui) throws IOException {
        this.gui = gui;

        GameManager.get().init(gui);
    }

    public void run() throws IOException {
        GameManager gamemanager = GameManager.get();

        int fps = 60;
        int frameTime = 1000 / fps;

        AudioManager.PlayMusic();

        while (running) { try {
            long now = System.currentTimeMillis();
            GameState state = gamemanager.getState();
            if (state == null) break;

            GUI.ACTION action = gui.getNextAction();
            state.keyPressed(action);

            state.step(now);
            state.render();

            if (gamemanager.quitRequest()) {
                running = false;
            }

            long elapsedTime = System.currentTimeMillis() -  now;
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
        AudioManager.stopMusic();
        gui.close();
    }
}