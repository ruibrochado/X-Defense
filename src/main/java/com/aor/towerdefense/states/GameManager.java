package com.aor.towerdefense.states;

import com.aor.towerdefense.audio.AudioService;
import com.aor.towerdefense.gui.GUI;
import com.aor.towerdefense.gui.input.MouseClickListener;
import com.aor.towerdefense.model.map.MapNumber;
import com.aor.towerdefense.states.menu.FinalMenuState;
import com.aor.towerdefense.states.menu.LevelWonMenuState;
import com.aor.towerdefense.states.menu.MainMenuState;

import java.io.IOException;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.EnumSet;
import java.util.Objects;

public final class GameManager implements Navigator {

    private final GUI gui;
    private final AudioService audio;
    private final Deque<GameState> stack = new ArrayDeque<>();
    private final EnumSet<MapNumber> completedMaps = EnumSet.noneOf(MapNumber.class);
    private GameState gameState;
    private boolean quitRequest = false;

    public GameManager(GUI gui, AudioService audio) {
        this.gui = Objects.requireNonNull(gui, "gui");
        this.audio = Objects.requireNonNull(audio, "com/aor/towerdefense/audio");
        resetCampaign();
        changeState(new MainMenuState(this.gui, this, this.audio));
    }

    public GameState getState() {
        return gameState;
    }

    public boolean quitRequest() {
        return quitRequest;
    }

    @Override
    public void quit() {
        quitRequest = true;
    }

    @Override
    public void changeState(GameState state) {
        activate(state);
    }

    @Override
    public void startMap(MapNumber mapNumber) {
        try {
            changeState(new MapState(gui, this, mapNumber, audio));
        } catch (IOException e) {
            throw new IllegalStateException("Failed to start map: " + mapNumber, e);
        }
    }

    private void activate(GameState next) {
        this.gameState = Objects.requireNonNull(next, "next");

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
        if (!stack.isEmpty()) activate(stack.pop());
    }

    @Override
    public void clearHistory() {
        stack.clear();
    }

    @Override
    public void resetCampaign() {
        completedMaps.clear();
    }

    @Override
    public void onLevelWon(MapNumber mapNumber) {
        completedMaps.add(mapNumber);

        boolean finishedAll = completedMaps.containsAll(EnumSet.allOf(MapNumber.class));
        if (finishedAll) {
            changeState(new FinalMenuState(gui, this, audio));
        } else {
            changeState(new LevelWonMenuState(gui, this, audio));
        }
    }

    @Override
    public boolean isMapCompleted(MapNumber mapNumber) {
        return completedMaps.contains(mapNumber);
    }
}
