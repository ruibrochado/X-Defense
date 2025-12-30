package com.aor.towerdefense.states;

import com.aor.towerdefense.gui.GUI;

import java.io.IOException;

public interface GameState {
    void render() throws IOException;

    default void keyPressed(GUI.ACTION action){}

    void step(long time);
}
