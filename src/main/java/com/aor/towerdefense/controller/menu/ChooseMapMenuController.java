package com.aor.towerdefense.controller.menu;

import com.aor.towerdefense.model.map.MapNumber;
import com.aor.towerdefense.states.Navigator;

import java.util.Objects;

public class ChooseMapMenuController {
    private final Navigator navigator;

    public ChooseMapMenuController(Navigator navigator) {
        this.navigator = Objects.requireNonNull(navigator, "navigator");
    }

    public boolean isCompleted(MapNumber map) {
        return navigator.isMapCompleted(map);
    }

    public void onSelectMap(MapNumber map) {
        navigator.startMap(map);
    }
}
