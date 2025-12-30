package com.aor.towerdefense.gui.widgets;

import com.aor.towerdefense.gui.GUI;
import com.aor.towerdefense.model.Position;
import com.aor.towerdefense.viewer.Color;

import java.io.IOException;

public class Button {
    private final Position position;
    private final Runnable onClick;   // code that runs when you click the button
    private String text;
    private boolean isActive = false; // has this button been clicked?
    private boolean visible = true;
    private boolean enabled = true;
    private final Color textColor;
    private final Color bgColor;

    public Button(Position position, String text, Runnable onClick, Color textColor, Color bgColor) {
        this.position = position;
        this.text = text;
        this.onClick = onClick;
        this.textColor = textColor;
        this.bgColor = bgColor;
    }

    public void setText(String text) {
        this.text = text;
    }

    public void setVisible(boolean visible) {
        this.visible = visible;
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }

    //verify if clickPos is inside the button limits
    public boolean contains(Position clickPos) {
        if (!visible || !enabled) return false;

        int buttonWidth = text.length() + 2; // Text + padding
        return clickPos.getX() >= position.getX() &&
                clickPos.getX() <= position.getX() + buttonWidth &&
                clickPos.getY() >= position.getY() - 1 &&
                clickPos.getY() <= position.getY() + 1; // Buttons are 3 rows high now
    }

    public void draw(GUI gui) throws IOException {
        if (!visible) return;
        gui.drawButton(position, text, isActive, textColor, bgColor);
    }

    public void setActive(boolean active) {
        this.isActive = active && visible && enabled;
    }

    public void click() {
        if (!visible || !enabled) return;
        if (onClick != null) onClick.run();
    }
}