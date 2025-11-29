package model;
import com.googlecode.lanterna.SGR;
import com.googlecode.lanterna.TerminalPosition;
import com.googlecode.lanterna.TextCharacter;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.screen.Screen;
import gui.GUI;
import viewer.Color;

public class Tower extends Element {
    public Tower(Position position){
        super(position);
    }

    public Tower(int x, int y){
        super(x,y);
    }

    @Override
    public void draw(GUI gui) {
        gui.drawChar(new Position(position.getX(), position.getY()), '/', Color.WHITE);
        gui.drawChar(new Position(position.getX()+1, position.getY()), '\\', Color.WHITE);
        gui.drawChar(new Position(position.getX()+1, position.getY()+1), '/', Color.WHITE);
        gui.drawChar(new Position(position.getX(), position.getY()+1), '\\', Color.WHITE);
    }
}
