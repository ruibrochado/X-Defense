package states;

import audio.AudioService;
import gui.Button;
import gui.GUI;
import model.Position;
import model.map.MapNumber;
import viewer.Color;
import viewer.menu.ChooseMapMenuViewer;

import java.io.IOException;

public class ChooseMapMenuState extends StateWithButtons {
    private final ChooseMapMenuViewer viewer;

    public ChooseMapMenuState(GUI gui, Navigator navigator, AudioService audio) {
        super(gui, navigator, audio);
        this.viewer = new ChooseMapMenuViewer(gui);

        initButtons();
    }

    @Override
    protected void setupButtons() {
        buttonManager.addButton(makeMapButton(
                new Position(38, 15),
                MapNumber.MAP1,
                "MAP 1 (EASY)"
        ));

        buttonManager.addButton(makeMapButton(
                new Position(38, 18),
                MapNumber.MAP2,
                "MAP 2 (MEDIUM)"
        ));

        buttonManager.addButton(makeMapButton(
                new Position(38, 21),
                MapNumber.MAP3,
                "MAP 3 (HARD)"
        ));
    }

    private Button makeMapButton(Position pos, MapNumber map, String label) {
        boolean done = navigator.isMapCompleted(map);

        String text = (done ? "[X] " : "[ ] ") + label;
        Color textColor = done ? Color.GREEN : Color.WHITE;

        return new Button(pos, text, () -> navigator.startMap(map), textColor, Color.BLACK);
    }

    @Override
    protected void drawBackground() throws IOException {
        viewer.draw();
    }

    @Override
    public void keyPressed(GUI.ACTION action) {
        switch (action) {
        }
    }
}
