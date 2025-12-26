package states;

import gui.GUI;
import gui.MouseClickListener;
import model.map.MapNumber;

import java.io.IOException;
import java.util.ArrayDeque;
import java.util.Deque;

public class GameManager implements Navigator {
    private static GameManager gameManager;
    private GUI gui;
    private GameState gameState;
    private boolean quitRequest = false;
    private final Deque<GameState> stack = new ArrayDeque<>();

    //cus singleton dp -> otherwise any class can do new GameManager()
    private GameManager(){}

    public void init(GUI gui) {
        this.gui = gui;
        changeState(new MainMenuState(gui, this));
    }

    public GameState getState() {
        return gameState;
    }

    public static GameManager get() {
        if (gameManager == null) {
            gameManager = new GameManager();
        }
        return gameManager;
    }

    //boolean function to quit game is necessary -> implemented due to singleton dp
    public boolean quitRequest() {
        return quitRequest;
    }

    @Override
    public void quit() {
        quitRequest = true;
    }

    //im not sure about this function -> revise!!!
    @Override
    public void changeState(GameState state) {
        activate(state);
    }

    @Override
    public void startMap(MapNumber mapNumber) {
        try {
            changeState(new MapState(gui, this, mapNumber));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void activate(GameState next) {
        this.gameState = next;

        //only the active state receives mouse clicks
        if (next instanceof MouseClickListener) {
            gui.setMouseClickListener((MouseClickListener) next);
        } else {
            gui.setMouseClickListener(null);
        }
    }

    @Override
    public void pushState(GameState state) {
        if (gameState != null) stack.push(gameState);
        activate(state);
    }

    @Override
    public void popState() {
        if (!stack.isEmpty()) {
            activate(stack.pop());
        }
    }

    @Override
    public void clearHistory() {
        stack.clear();
    }
}
