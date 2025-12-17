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
    protected final Navigator navigator;

    protected StateWithButtons(GUI gui, Navigator navigator) {
        this.gui = gui;
        this.buttonManager = new ButtonManager();
        this.navigator = navigator;
        //setupButtons();
        //gui.setMouseClickListener(this);
    }

    //check this!!!
    protected final void initButtons() {
        //buttonManager.clear();
        setupButtons();
    }

    protected abstract void setupButtons();

    protected abstract void drawBackground() throws IOException;

    @Override
    public void onMouseClick(Position position) {
        buttonManager.handleMouseClick(position);
    }

    @Override
    public final void render() throws IOException {
        gui.clear();
        drawBackground();
        drawButtons();
        gui.refresh();
    }

    @Override
    public void step(long time) {}

    protected void drawButtons() throws IOException {
        buttonManager.drawButtons(gui);
    }
}
