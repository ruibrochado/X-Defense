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
        gui.drawRectangle(topleft,1,2, Color.WHITE);
    }
}
