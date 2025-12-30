package com.aor.towerdefense.gui.widgets;

import com.aor.towerdefense.gui.GUI;
import com.aor.towerdefense.model.Position;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * controls all buttons, detects when they've been activated and runs their onClick runnable
 */
public class ButtonManager {
    private final List<Button> buttons = new ArrayList<>(); // list of all buttons
    private Button activeButton = null; // if != null stores the button information that will be used in the next click

    public void addButton(Button button) {
        buttons.add(button);
    }

    /**
     * activates onClicks
     */
    public void handleMouseClick(Position clickPos) {
        // verifies if the click was inside a button
        for (Button button : buttons) {
            if (button.contains(clickPos)) {
                // deactivates the previous button
                if (activeButton != null && activeButton != button) {
                    activeButton.setActive(false);
                }
                // activates the new button
                button.setActive(true);
                activeButton = button;
                button.click();
                return;
            }
        }
        if (activeButton != null) {
            activeButton.setActive(false);
            activeButton = null;
        }
    }

    public void drawButtons(GUI gui) throws IOException {
        for (Button button : buttons) {
            button.draw(gui);
        }
    }
}