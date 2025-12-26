package com.aor.towerdefense.model.map.route.strategy;

import com.aor.towerdefense.model.Position;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class MapThreeStrategy implements PathStrategy {
    private final Random random;

    public MapThreeStrategy(Random random) {
        this.random = random;
    }

    @Override
    public List<Position> getPath() {
        int choice = random.nextInt(4); // Gera 0, 1, 2 ou 3

        return switch (choice) {
            case 0 -> createRoute1();
            case 1 -> createRoute2();
            case 2 -> createRoute3();
            case 3 -> createRoute4();
            default -> createRoute1();
        };
    }

    // upper horizontal route y=11
    private List<Position> createRoute1() {
        List<Position> path = new ArrayList<>();
        for (int x = 1; x <= 73; x++) path.add(new Position(x, 11));
        return path;
    }

    // lower horizontal route y=22
    private List<Position> createRoute2() {
        List<Position> path = new ArrayList<>();
        for (int x = 1; x <= 73; x++) path.add(new Position(x, 22));
        return path;
    }

    // leftmost vertical line x=27
    private List<Position> createRoute3() {
        List<Position> path = new ArrayList<>();
        // Exemplo: Meio da tela
        for (int y = 1; y <= 35; y++) path.add(new Position(27, y));
        return path;
    }

    // rightmost vertical line x=51
    private List<Position> createRoute4() {
        List<Position> path = new ArrayList<>();
        // Exemplo: Ziguezague ou outra linha reta
        for (int y = 1; y <= 35; y++) path.add(new Position(51, y));
        return path;
    }
}
