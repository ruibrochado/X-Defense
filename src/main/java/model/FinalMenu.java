package model;

public enum FinalMenu {
    FINAL("menu/finalmenu.png");

    private final String resourcePath;

    FinalMenu(String resourcePath) {
        this.resourcePath = resourcePath;
    }

    public String getResourcePath() {
        return resourcePath;
    }
}
