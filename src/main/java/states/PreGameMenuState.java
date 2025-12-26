package states;

import gui.Button;
import gui.GUI;
import model.Position;
import model.map.MapNumber;
import viewer.Color;
import viewer.menu.PreGameMenuViewer;

import java.io.IOException;

public class PreGameMenuState extends StateWithButtons {
    private final PreGameMenuViewer viewer;

    public PreGameMenuState(GUI gui, Navigator navigator) {
        super(gui, navigator);
        this.viewer = new PreGameMenuViewer(gui);

        //when everything is created/done, initialize buttons
        initButtons();
    }

    @Override
    protected void setupButtons() {
        Button startBtn = new Button(new Position(40, 30), "CHOOSE MENU", () -> {
            navigator.changeState(new ChooseMapMenuState(gui, navigator));
        }, Color.WHITE, Color.BLACK);
        buttonManager.addButton(startBtn);
    }

    @Override
    protected void drawBackground() throws IOException {
        viewer.draw();
    }

    @Override
    public void keyPressed(GUI.ACTION action) {
        //temporary implementation
        switch (action) {
            default -> {
            }
        }
    }
}
