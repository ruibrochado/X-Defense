package gui;

import model.Position;
import viewer.Color;

import java.io.IOException;

public interface GUI {
    void clear();

    void refresh() throws IOException;

    void close() throws IOException;

    int getWidth();

    int getHeight();

    void drawChar(Position position, char c, Color color);

    void drawText(Position position, String text, Color color);

    void drawRectangle(Position position, int width, int height, Color color);

    ACTION getNextAction() throws IOException; // ações de teclado

    enum ACTION {
        PAUSE,
        QUIT,
        NONE
    }
}
