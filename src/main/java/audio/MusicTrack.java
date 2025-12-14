package audio;

public enum MusicTrack {
    MUSIC1("music/music1.wav");

    private final String resourcePath;

    MusicTrack(String resourcePath) {
        this.resourcePath = resourcePath;
    }

    public String getResourcePath() {
        return resourcePath;
    }

    public java.net.URL getURL(){
        return MusicTrack.class.getClassLoader().getResource(resourcePath);
    }
}
