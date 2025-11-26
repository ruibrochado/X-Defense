package model;
import com.googlecode.lanterna.SGR;
import com.googlecode.lanterna.TerminalPosition;
import com.googlecode.lanterna.TextCharacter;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.screen.Screen;

public class Tower extends Element {
    public Tower(Position position){
        super(position);
    }

    public Tower(int x, int y){
        super(x,y);
    }

    @Override
    public void draw(TextGraphics graphics) {
        graphics.setForegroundColor(TextColor.Factory.fromString("#000000"));
        graphics.enableModifiers(SGR.BOLD);
        graphics.putString(new TerminalPosition(position.get_x(), position.get_y()), "\\");
        graphics.putString(new TerminalPosition(position.get_x()+1, position.get_y()), "/");
        graphics.putString(new TerminalPosition(position.get_x()+1, position.get_y()+1), "\\");
        graphics.putString(new TerminalPosition(position.get_x(), position.get_y()+1), "/");
    }
}
