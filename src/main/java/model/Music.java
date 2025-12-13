package model;

public enum Music {
    MUSIC1("music/music1.wav");

    private final String resourcePath;

    Music(String resourcePath) {
        this.resourcePath = resourcePath;
    }

    public String getResourcePath() {
        return resourcePath;
    }

    public java.net.URL getURL(){
        return Music.class.getClassLoader().getResource(resourcePath);
    }
}
