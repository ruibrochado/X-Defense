package com.aor.towerdefense.viewer;

import com.googlecode.lanterna.TextColor;

public enum Color {
    WHITE(TextColor.Factory.fromString("#FFFFFF")),
    BLACK(TextColor.Factory.fromString("#000000")),
    RED(TextColor.Factory.fromString("#FF0000")),
    GREEN(TextColor.Factory.fromString("#00FF00")),
    BLUE(TextColor.Factory.fromString("#0000FF")),
    BLUE1(TextColor.Factory.fromString("#464998")),
    GREY(TextColor.Factory.fromString("#A0A0A0")),
    YELLOW(TextColor.Factory.fromString("#F7DA48")),
    CYAN(TextColor.Factory.fromString("#00FFFF"));

    private final TextColor textColor;

    Color(TextColor textColor) {
        this.textColor = textColor;
    }

    public TextColor toTextColor() {
        return textColor;
    }
}
