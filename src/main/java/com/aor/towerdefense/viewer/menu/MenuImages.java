package com.aor.towerdefense.viewer.menu;

public enum MenuImages {
    FINAL("menu/finalmenu.png"),
    GAMEOVER("menu/gameover.png"),
    WON("menu/victory.png"),
    PAUSE("menu/pause.png"),
    OPTIONS("menu/options.png");

    private final String resourcePath;

    MenuImages(String resourcePath) {
        this.resourcePath = resourcePath;
    }

    public String getResourcePath() {
        return resourcePath;
    }
}
