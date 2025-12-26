package com.aor.towerdefense.model.map;

import com.aor.towerdefense.model.Position;
import com.aor.towerdefense.model.map.route.LevelOneRoute;
import com.aor.towerdefense.model.map.route.LevelTwoRoute;
import com.aor.towerdefense.model.map.route.strategy.FixedPathStrategy;
import com.aor.towerdefense.model.map.route.strategy.MapThreeStrategy;
import com.aor.towerdefense.model.map.route.strategy.PathStrategy;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import java.util.Random;

public class MapModel {
    private MapNumber currentMap;
    private BufferedImage sprite;
    private boolean[][] buildable;
    private PathStrategy pathStrategy;

    public MapModel(MapNumber initialMap) throws IOException {
        setMap(initialMap);
    }

    public PathStrategy getPathStrategy() {
        return pathStrategy;
    }

    public void setMap(MapNumber newMap) throws IOException {
        this.currentMap = newMap;
        this.sprite = loadSprite(newMap.getResourcePath());

        switch (newMap) {
            case MAP1:
                this.pathStrategy = new FixedPathStrategy(new LevelOneRoute().getFullPath());
                break;
            case MAP2:
                this.pathStrategy = new FixedPathStrategy(new LevelTwoRoute().getFullPath());
                break;
            case MAP3:
                this.pathStrategy = new MapThreeStrategy(new Random());
                break;
        }

        buildable = new boolean[sprite.getHeight()][sprite.getWidth()];
        for (int y = 0; y < sprite.getHeight(); y++) {
            for (int x = 0; x < sprite.getWidth(); x++) {
                int argb = sprite.getRGB(x, y);

                int alpha = (argb >> 24) & 0xFF;
                int red = (argb >> 16) & 0xFF;
                int green = (argb >> 8) & 0xFF;
                int blue = argb & 0xFF;

                if (alpha == 0) {
                    buildable[y][x] = false;
                    continue;
                }

                int rgb = argb & 0x00FFFFFF; // 0xRRGGBB
                buildable[y][x] = !currentMap.getForbiddenRgb().contains(rgb);
            }
        }
    }

    private BufferedImage loadSprite(String resourcePath) throws IOException {
        InputStream is = getClass().getClassLoader().getResourceAsStream(resourcePath);
        if (is == null) throw new IllegalStateException("Map image not found. Path " + resourcePath);
        return ImageIO.read(is);
    }

    public BufferedImage getSprite() {
        return sprite;
    }

    public int getWidth() {
        return sprite.getWidth();
    }

    public int getHeight() {
        return sprite.getHeight();
    }

    public MapNumber getCurrentMap() {
        return currentMap;
    }

    public boolean isBuildable(Position p) {
        int x = p.getX(), y = p.getY();
        if (y < 0 || y >= buildable.length) return false;
        if (x < 0 || x >= buildable[0].length) return false;
        return buildable[y][x];
    }
}
