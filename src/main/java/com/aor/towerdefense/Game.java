package com.aor.towerdefense;

import com.aor.towerdefense.audio.AudioService;
import com.aor.towerdefense.gui.GUI;
import com.aor.towerdefense.states.GameManager;
import com.aor.towerdefense.states.GameState;

import java.io.IOException;

public class Game {
    private static final String BackgroundMusic = "/music/music1.wav";
    private final GUI gui;
    private final GameManager gameManager;
    private final AudioService audio;
    private boolean running = true;

    public Game(GUI gui, AudioService audio) throws IOException {
        this.gui = gui;
        this.audio = audio;
        this.gameManager = new GameManager(gui, audio);
    }

    public void run() throws IOException {
        int fps = 60;
        int frameTime = 1000 / fps;

        audio.playLoop(BackgroundMusic);

        while (running) {
            try {
                long now = System.currentTimeMillis();
                GameState state = gameManager.getState();
                if (state == null) break;

                GUI.ACTION action = gui.getNextAction();
                state.keyPressed(action);

                state.step(now);
                state.render();

                if (gameManager.quitRequest()) {
                    running = false;
                }

                long elapsedTime = System.currentTimeMillis() - now;
                long sleepTime = frameTime - elapsedTime;

                try {
                    if (sleepTime > 0) Thread.sleep(sleepTime);
                } catch (InterruptedException ignored) {
                }
            }

            //ajudar no debug
            catch (Exception e) {
                System.err.println("CRASH DETECTED:");
                e.printStackTrace();
                running = false;
            }
        }
        audio.stop();
        gui.close();
    }
}