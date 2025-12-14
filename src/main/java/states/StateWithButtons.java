package states;

import gui.ButtonManager;
import gui.GUI;
import gui.MouseClickListener;
import model.Position;

import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;
import java.io.IOException;

public abstract class StateWithButtons implements GameState, MouseClickListener {
    protected final GUI gui;
    protected final ButtonManager buttonManager;

    public StateWithButtons(GUI gui) {
        this.gui = gui;
        this.buttonManager = new ButtonManager();
        setupButtons();
        gui.setMouseClickListener(this);
    }

    protected abstract void setupButtons();

    @Override
    public void onMouseClick(Position position) {
        buttonManager.handleMouseClick(position);
    }

    protected void drawButtons() throws IOException {
        buttonManager.drawButtons(gui);
    }
}
