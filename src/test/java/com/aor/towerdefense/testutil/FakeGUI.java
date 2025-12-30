package com.aor.towerdefense.testutil;

import com.aor.towerdefense.gui.GUI;
import com.aor.towerdefense.gui.input.MouseClickListener;
import com.aor.towerdefense.model.Position;
import com.aor.towerdefense.viewer.Color;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class FakeGUI implements GUI {

    public final List<DrawCharCall> drawChars = new ArrayList<>();
    public final List<DrawTextCall> drawTexts = new ArrayList<>();
    public final List<DrawRectCall> drawRects = new ArrayList<>();
    public final List<DrawPixelCall> drawPixels = new ArrayList<>();
    public final List<DrawButtonCall> drawButtons = new ArrayList<>();
    private final int width;
    private final int height;
    public boolean cleared = false;
    public boolean refreshed = false;
    public boolean closed = false;
    private ACTION nextAction = ACTION.NONE;
    private MouseClickListener mouseClickListener;

    public FakeGUI(int width, int height) {
        this.width = width;
        this.height = height;
    }

    public MouseClickListener getMouseClickListener() {
        return mouseClickListener;
    }

    @Override
    public void setMouseClickListener(MouseClickListener listener) {
        this.mouseClickListener = listener;
    }

    @Override
    public void clear() {
        cleared = true;
    }

    @Override
    public void refresh() throws IOException {
        refreshed = true;
    }

    @Override
    public void close() throws IOException {
        closed = true;
    }

    @Override
    public int getWidth() {
        return width;
    }

    @Override
    public int getHeight() {
        return height;
    }

    @Override
    public void drawChar(Position position, char c, Color color) {
        drawChars.add(new DrawCharCall(position, c, color));
    }

    @Override
    public void drawText(Position position, String text, Color textcolor, Color backgroundcolor) {
        drawTexts.add(new DrawTextCall(position, text, textcolor, backgroundcolor));
    }

    @Override
    public void drawRectangle(Position position, int width, int height, Color color) {
        drawRects.add(new DrawRectCall(position, width, height, color));
    }

    @Override
    public void drawPixel(Position position, int r, int g, int b) {
        drawPixels.add(new DrawPixelCall(position, r, g, b));
    }

    @Override
    public ACTION getNextAction() throws IOException {
        return nextAction;
    }

    public void setNextAction(ACTION action) {
        this.nextAction = action;
    }

    @Override
    public void drawButton(Position position, String text, boolean isActive, Color textColor, Color bgColor) throws IOException {
        drawButtons.add(new DrawButtonCall(position, text, isActive, textColor, bgColor));
    }

    public record DrawCharCall(Position pos, char c, Color color) {
    }

    public record DrawTextCall(Position pos, String text, Color fg, Color bg) {
    }

    public record DrawRectCall(Position pos, int w, int h, Color color) {
    }

    public record DrawPixelCall(Position pos, int r, int g, int b) {
    }

    public record DrawButtonCall(Position pos, String text, boolean active, Color textColor, Color bgColor) {
    }
}
