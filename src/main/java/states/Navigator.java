package states;

import model.map.MapNumber;

public interface Navigator {
    void changeState(GameState state);
    void startMap(MapNumber mapNumber);
    void quit();
}
