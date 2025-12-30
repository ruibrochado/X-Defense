package com.aor.towerdefense.gui;

import com.aor.towerdefense.gui.input.MouseClickListener;
import com.aor.towerdefense.model.Position;
import com.aor.towerdefense.viewer.Color;

import java.io.IOException;

public interface GUI {
    void clear();

    void refresh() throws IOException;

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
        PLAY,
        QUIT,
        NONE,
        MAP1,
        MAP2,
        MAP3,
        CANCEL_TOWER
    }
}

