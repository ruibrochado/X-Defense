package viewer.game;

import gui.GUI;
import model.Position;
import model.Tower;
import viewer.Color;


public class TowerViewer {

    public void draw(GUI gui, Tower tower){
        draw(gui, tower.getPosition());
    }

    public void draw(GUI gui, Position topleft){
        gui.drawChar(new Position(topleft.getX(), topleft.getY()), '/', Color.BLACK);
        gui.drawChar(new Position(topleft.getX() + 1, topleft.getY()), '\\', Color.BLACK);
        gui.drawChar(new Position(topleft.getX() + 1, topleft.getY() + 1), '/', Color.BLACK);
        gui.drawChar(new Position(topleft.getX(), topleft.getY() + 1), '\\', Color.BLACK);
    }
}
