import gui.GUI;
import model.Position;
import model.Tower;
import states.GameState;
import states.MainMenuState;
import model.map.MapNumber;
import states.MapState;
import states.PauseMenuState;
import viewer.Color;
import viewer.game.MapViewer;
import viewer.game.TowerViewer;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Game {
    private final GUI gui;
    private GameState state;
    private boolean running = true;
    private final MapViewer mapviewer;
    private List<Tower> towers = new ArrayList<>();

    public Game(GUI gui) throws IOException {
        this.gui = gui;
        this.state = new MainMenuState(gui);
        this.mapviewer = new MapViewer(MapNumber.MAP1, new Position(0, 0));
    }

    /* posto no MapState.java
     private void draw() throws IOException {
        gui.clear();

        mapviewer.draw(gui);
        gui.drawText(new Position(75, 1), "Hello World", Color.RED);


        gui.refresh();
    }
    */

    public void run() throws IOException {
        while (running) {
            state.menu();
            GUI.ACTION action = gui.getNextAction();
            state.keyPressed(action);

            if (gui.hasPendingTowerPosition()) {
                Position position = gui.getPendingTowerPosition();
                placeTower(position);
            }

            drawTowers();
            gui.refresh();
            //draw();
            //GUI.ACTION action = gui.getNextAction();

            switch (action) {
                case QUIT -> running = false;
                case PLAY -> state = new MapState(gui, mapviewer);
                case PAUSE  -> state = new PauseMenuState(gui);

                default -> {
                }
            }
        }
        gui.close();
    }

    private void placeTower(Position position) {
        if (isValidTowerPosition(position)) {
            Tower newTower = new Tower(position);
            towers.add(newTower);
            System.out.println("Torre colocada em: " + position.getX() + ", " + position.getY());
        } else {
            System.out.println("Não podes colocar torre aqui!");
        }
    }

    private boolean isValidTowerPosition(Position position) {
        // lógica temporária (ainda vamos ter de alterar de mapa para mapa)
        return position.getX() >= 0 && position.getX() < 70 &&
                position.getY() >= 0 && position.getY() < 40;
    }

    private void drawTowers() {
        TowerViewer towerViewer = new TowerViewer();
        for (Tower tower : towers) {
            towerViewer.draw(gui, tower);
        }
    }

    /* posto no MapState.java
    private void setMapSafe(MapNumber n) {
        try {
            mapviewer.setMap(n);
        } catch (IOException e) {
        }
    }

    private void menuMap() throws IOException {
        gui.clear();
        draw();
    }
    */
}
