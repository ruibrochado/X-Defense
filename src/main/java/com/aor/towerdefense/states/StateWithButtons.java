package states;

import audio.AudioService;
import gui.ButtonManager;
import gui.GUI;
import gui.MouseClickListener;
import model.Position;

import java.io.IOException;

public abstract class StateWithButtons implements GameState, MouseClickListener {
    protected final GUI gui;
    protected final ButtonManager buttonManager;
    protected final Navigator navigator;
    protected final AudioService audio;

    protected StateWithButtons(GUI gui, Navigator navigator, AudioService audio) {
        this.gui = gui;
        this.buttonManager = new ButtonManager();
        this.navigator = navigator;
        this.audio = audio;
    }

    //check this!!!
    protected final void initButtons() {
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
    public void step(long time) {
    }

    protected void drawButtons() throws IOException {
        buttonManager.drawButtons(gui);
    }
}
