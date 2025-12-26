package states;

import model.map.MapNumber;

public interface Navigator {
    void changeState(GameState state);

    void startMap(MapNumber mapNumber);

    void quit();

    void pushState(GameState state);

    void popState();

    void clearHistory();

    void onLevelWon(MapNumber mapNumber);

    void resetCampaign();

    boolean isMapCompleted(MapNumber mapNumber);
}
