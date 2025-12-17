package gui;

import com.googlecode.lanterna.TerminalPosition;
import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import model.Position;
import viewer.Color;

import java.io.IOException;

public class Button {
    private final Position position;
    private String text;
    private final Runnable onClick;   // código a correr quando clicas no botão
    private boolean isActive = false; // este botão foi clicado?
    private boolean visible = true;
    private boolean enabled = true;
    private Color textColor;
    private Color bgColor;

    public Button(Position position, String text, Runnable onClick,  Color textColor, Color bgColor) {
        this.position = position;
        this.text = text;
        this.onClick = onClick;
        this.textColor = textColor;
        this.bgColor = bgColor;
    }

    public void setText(String text) { this.text = text; }
    public String getText() { return text; }
    public void setVisible(boolean visible) { this.visible = visible; }
    public boolean isVisible() { return visible; }
    public void setEnabled(boolean enabled) { this.enabled = enabled; }
    public boolean isEnabled() { return enabled; }
    public Color getTextColor() {
        return  textColor;
    }
    public Color getBgColor() {
        return  bgColor;
    }

    /**
     * verificar se clickPos está dentro dos limites do botão
     */
    public boolean contains(Position clickPos) {
        if (!visible || !enabled) return false;

        int buttonWidth = text.length() + 2; // Text + padding
        return clickPos.getX() >= position.getX() &&
                clickPos.getX() <= position.getX() + buttonWidth &&
                clickPos.getY() >= position.getY()-1 &&
                clickPos.getY() <= position.getY()+1 ; // Buttons are 3 rows high now
    }

    public void draw(GUI gui) throws IOException {
        if (!visible) return;
        gui.drawButton(position,text,isActive,textColor,bgColor);
    }

    public void setActive(boolean active) { this.isActive = active; }
    public void click() {
        if (!enabled) return;
        onClick.run();
    }
}