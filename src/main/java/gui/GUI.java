package gui;

import model.Position;
import viewer.Color;

import java.io.IOException;

public interface GUI {
    void clear();

    void refresh();

    void close() throws IOException;

    int getWidth();

    int getHeight();

    void drawChar(Position position, char c, Color color);

    void drawText(Position position, String text, Color textcolor, Color backgroundcolor);

    void drawRectangle(Position position, int width, int height, Color color);

    void drawPixel(Position position, int r, int g, int b);

    ACTION getNextAction() throws IOException;

    boolean hasPendingTowerPosition();

    Position getPendingTowerPosition();

    enum ACTION {
        PAUSE,
        QUIT,
        OPTIONS,
        NONE,
        PLAY,
        MAP1,
        MAP2,
        MAP3
    }
}

