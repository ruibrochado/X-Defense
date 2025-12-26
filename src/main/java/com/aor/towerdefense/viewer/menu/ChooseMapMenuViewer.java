package com.aor.towerdefense.viewer.menu;

import com.aor.towerdefense.gui.GUI;
import com.aor.towerdefense.model.Position;
import com.aor.towerdefense.viewer.Color;

import java.io.IOException;

public class ChooseMapMenuViewer {
    private final GUI gui;

    public ChooseMapMenuViewer(GUI gui) {
        this.gui = gui;
    }

    public void draw() throws IOException {
        gui.drawText(new Position(41, 5), "CHOOSE MAP:", Color.WHITE, Color.BLACK);
    }
}
