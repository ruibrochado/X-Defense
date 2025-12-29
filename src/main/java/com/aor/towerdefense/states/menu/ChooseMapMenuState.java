package com.aor.towerdefense.states.menu;

import com.aor.towerdefense.audio.AudioService;
import com.aor.towerdefense.controller.menu.ChooseMapMenuController;
import com.aor.towerdefense.gui.widgets.Button;
import com.aor.towerdefense.gui.GUI;
import com.aor.towerdefense.model.Position;
import com.aor.towerdefense.model.map.MapNumber;
import com.aor.towerdefense.states.Navigator;
import com.aor.towerdefense.states.StateWithButtons;
import com.aor.towerdefense.viewer.Color;
import com.aor.towerdefense.viewer.menu.ChooseMapMenuViewer;

import java.io.IOException;

public class ChooseMapMenuState extends StateWithButtons {
    private final ChooseMapMenuViewer viewer;
    private final ChooseMapMenuController controller;

    public ChooseMapMenuState(GUI gui, Navigator navigator, AudioService audio) {
        super(gui, navigator, audio);
        this.viewer = new ChooseMapMenuViewer(gui);
        this.controller = new ChooseMapMenuController(navigator);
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
        boolean done = controller.isCompleted(map);

        String text = (done ? "[X] " : "[ ] ") + label;
        Color textColor = done ? Color.GREEN : Color.WHITE;

        return new Button(pos, text, () -> controller.onSelectMap(map), textColor, Color.BLACK);
    }

    @Override
    protected void drawBackground() throws IOException {
        viewer.draw();
    }
}
