package com.aor.towerdefense.model.map;

import java.util.Set;

public enum MapNumber {
    MAP1("maps/map1.png", Set.of(0x000000, 0x1680DA, 0x116EBD), 300, 100),
    MAP2("maps/map2.png", Set.of(0xFFFFFF, 0xBABABA, 0x292929, 0x343232, 0x9D9D9D, 0x434343), 250, 100),
    MAP3("maps/map3.png", Set.of(0x000000), 200, 80);

    private final String resourcePath;
    private final Set<Integer> forbiddenRgb;
    private final int startingCoins;
    private final int startingBaseHp;

    MapNumber(String resourcePath, Set<Integer> forbiddenRgb, int startingCoins, int startingBaseHp) {
        this.resourcePath = resourcePath;
        this.forbiddenRgb = forbiddenRgb;
        this.startingCoins = startingCoins;
        this.startingBaseHp = startingBaseHp;
    }

    public String getResourcePath() {
        return resourcePath;
    }

    public Set<Integer> getForbiddenRgb() {
        return forbiddenRgb;
    }

    public int getStartingCoins() {
        return startingCoins;
    }

    public int getStartingBaseHp() {
        return startingBaseHp;
    }
}
