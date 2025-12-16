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
        /*gui.drawChar(new Position(topleft.getX(), topleft.getY()), '/', Color.BLACK);
        gui.drawChar(new Position(topleft.getX() + 1, topleft.getY()), '\\', Color.BLACK);
        gui.drawChar(new Position(topleft.getX() + 1, topleft.getY() + 1), '/', Color.BLACK);
        gui.drawChar(new Position(topleft.getX(), topleft.getY() + 1), '\\', Color.BLACK);
    */
        //1-pixel tower -> test
        gui.drawChar(new Position(topleft.getX(), topleft.getY()), 'T', Color.BLACK);

        //9-pixel tower -> test
        /*
        int x = topleft.getX();
        int y = topleft.getY();

        gui.drawChar(new Position(x,     y),     '/', Color.BLACK);
        gui.drawChar(new Position(x + 1, y),     '^', Color.BLACK);
        gui.drawChar(new Position(x + 2, y),     '\\', Color.BLACK);

        gui.drawChar(new Position(x,     y + 1), '|', Color.BLACK);
        gui.drawChar(new Position(x + 1, y + 1), '#', Color.BLACK);
        gui.drawChar(new Position(x + 2, y + 1), '|', Color.BLACK);

        gui.drawChar(new Position(x,     y + 2), '\\', Color.BLACK);
        gui.drawChar(new Position(x + 1, y + 2), '_', Color.BLACK);
        gui.drawChar(new Position(x + 2, y + 2), '/', Color.BLACK);
        */
    }
}
