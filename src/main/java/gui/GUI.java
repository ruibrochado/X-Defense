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

    void drawButton(Position position, String text, boolean isActive, Color textColor, Color bgColor) throws IOException;

    void setMouseClickListener(MouseClickListener listener);

    enum ACTION {
        PAUSE,
        QUIT,
        OPTIONS,
        GAMEOVER,
        WON,
        PREGAME,
        CHOOSEMAP,
        FINAL,
        MUSIC,
        LEFTVOLUME,
        RIGHTVOLUME,
        NONE,
        PLAY,
        MAP1,
        MAP2,
        MAP3,
        CANCELTower
    }
}

