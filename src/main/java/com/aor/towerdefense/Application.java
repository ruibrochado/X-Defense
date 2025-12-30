package com.aor.towerdefense;

import com.aor.towerdefense.audio.AudioManager;
import com.aor.towerdefense.audio.AudioService;
import com.aor.towerdefense.gui.GUI;
import com.aor.towerdefense.gui.LanternaGUI;

import java.awt.*;
import java.io.IOException;
import java.net.URISyntaxException;

public class Application {

    public static void main(String[] args) throws IOException, FontFormatException, URISyntaxException {
        GUI gui = new LanternaGUI(90, 35);
        AudioService audio = new AudioManager();
        Game game = new Game(gui, audio);
        game.run();
    }
}
