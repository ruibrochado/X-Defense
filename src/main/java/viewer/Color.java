package viewer;

import com.googlecode.lanterna.TextColor;

public enum Color {
    WHITE(TextColor.Factory.fromString("#FFFFFF")),
    GREEN(TextColor.Factory.fromString("#00FF00")),
    RED(TextColor.Factory.fromString("#FF0000"));

    private final TextColor textColor;

    Color(TextColor textColor) {
        this.textColor = textColor;
    }

    public TextColor toTextColor() {
        return textColor;
    }
}
