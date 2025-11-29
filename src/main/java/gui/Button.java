package gui;

import com.googlecode.lanterna.TerminalPosition;
import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import model.Position;
import viewer.Color;

public class Button {
    private final Position position;
    private final String text;
    private final Runnable onClick;   // código a correr quando clicas no botão
    private boolean isActive = false; // este botão foi clicado?

    public Button(Position position, String text, Runnable onClick) {
        this.position = position;
        this.text = text;
        this.onClick = onClick;
    }

    /**
     * verificar se clickPos está dentro dos limites do botão
     */
    public boolean contains(Position clickPos) {
        int buttonWidth = text.length() + 2; // Text + padding
        return clickPos.getX() >= position.getX() &&
                clickPos.getX() <= position.getX() + buttonWidth &&
                clickPos.getY() == position.getY(); // Buttons are 1 row high
    }

    public void draw(TextGraphics graphics) {
        int buttonWidth = text.length() + 2;

        // cor baseado no estado do botão
        TextColor bgColor, textColor;
        if (isActive) {
            bgColor = Color.GREEN.toTextColor();
            textColor = Color.WHITE.toTextColor();
        } else {
            bgColor = Color.WHITE.toTextColor();
            textColor = Color.WHITE.toTextColor();
        }

        // draw background
        graphics.setBackgroundColor(bgColor);
        graphics.fillRectangle(
                new TerminalPosition(position.getX(), position.getY()),
                new TerminalSize(buttonWidth, 1),
                ' '
        );

        // draw texto
        graphics.setForegroundColor(textColor);
        graphics.putString(position.getX() + 1, position.getY(), text);
    }

    public void setActive(boolean active) { this.isActive = active; }
    public void click() { onClick.run(); }
}