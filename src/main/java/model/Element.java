package model;

import com.googlecode.lanterna.graphics.TextGraphics;
import gui.GUI;

public abstract class Element {
    protected Position position;

    public Element(Position position) {this.position = position;}

    public Element(int x, int y) {this.position = new Position(x, y);}

    public int get_x(){
        return position.getX();
    }

    public int get_y(){
        return position.getY();
    }

    void setPosition (Position position) {
        this.position =  position ;
    }

    public Position getPosition() {
        return position;
    }

    public abstract void draw(GUI gui);
}
