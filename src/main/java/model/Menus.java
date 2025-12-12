package model;

public enum Menus {
    FINAL("menu/finalmenu.png"),
    GAMEOVER("menu/gameover.png");

    private final String resourcePath;

    Menus(String resourcePath) {
        this.resourcePath = resourcePath;
    }

    public String getResourcePath() {
        return resourcePath;
    }
}
