package model.map;

public enum MapNumber {
    MAP1("maps/map1.png"),
    MAP2("maps/map2.png"),
    MAP3("maps/map3.png");

    private final String resourcePath;

    MapNumber(String resourcePath) {
        this.resourcePath = resourcePath;
    }

    public String getResourcePath() {
        return resourcePath;
    }
}
