package com.aor.towerdefense.model;

import com.aor.towerdefense.model.enemy.EnemyFactory;
import com.aor.towerdefense.model.enemy.EnemyType;
import com.aor.towerdefense.model.map.MapNumber;
import com.aor.towerdefense.model.map.route.strategy.PathStrategy;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class WaveManager {
    private final Arena arena;
    private final PathStrategy pathStrategy;
    private final List<Wave> waves;
    private final Queue<EnemyType> spawnQueue;
    private final long SPAWN_INTERVAL;
    private int currentWave = -1;
    private long timeSinceLastSpawn = 0;

    public WaveManager(Arena arena, MapNumber mapNumber, PathStrategy strategy) {
        this.arena = arena;
        this.pathStrategy = strategy;
        this.waves = new ArrayList<>();
        this.spawnQueue = new LinkedList<>();
        this.SPAWN_INTERVAL = switch (mapNumber) {
            case MAP1 -> 900;
            case MAP2 -> 800;
            case MAP3 -> 700;
        };

        initWaves(mapNumber);
    }

    private void initWaves(MapNumber mapNumber) {
        waves.clear();

        switch (mapNumber) {
            case MAP1 -> {
                waves.add(new Wave().addEnemy(EnemyType.RED, 10));
                waves.add(new Wave().addEnemy(EnemyType.RED, 8).addEnemy(EnemyType.GREEN, 6));
                waves.add(new Wave().addEnemy(EnemyType.BLUE, 6).addEnemy(EnemyType.RED, 8));
                waves.add(new Wave().addEnemy(EnemyType.GREEN, 10).addEnemy(EnemyType.YELLOW, 4));
                waves.add(new Wave().addEnemy(EnemyType.BLUE, 8).addEnemy(EnemyType.YELLOW, 8));
            }
            case MAP2 -> {
                waves.add(new Wave().addEnemy(EnemyType.RED, 12).addEnemy(EnemyType.GREEN, 6));
                waves.add(new Wave().addEnemy(EnemyType.BLUE, 8).addEnemy(EnemyType.RED, 10));
                waves.add(new Wave().addEnemy(EnemyType.YELLOW, 6).addEnemy(EnemyType.GREEN, 10));
                waves.add(new Wave().addEnemy(EnemyType.BLUE, 10).addEnemy(EnemyType.GREEN, 10));
                waves.add(new Wave().addEnemy(EnemyType.YELLOW, 10).addEnemy(EnemyType.BLUE, 8));
            }
            case MAP3 -> {
                waves.add(new Wave().addEnemy(EnemyType.RED, 12).addEnemy(EnemyType.GREEN, 8));
                waves.add(new Wave().addEnemy(EnemyType.GREEN, 12).addEnemy(EnemyType.YELLOW, 8));
                waves.add(new Wave().addEnemy(EnemyType.BLUE, 10).addEnemy(EnemyType.RED, 10));
                waves.add(new Wave().addEnemy(EnemyType.BLUE, 12).addEnemy(EnemyType.GREEN, 8));
                waves.add(new Wave().addEnemy(EnemyType.YELLOW, 14).addEnemy(EnemyType.GREEN, 10));
                waves.add(new Wave().addEnemy(EnemyType.BLUE, 14).addEnemy(EnemyType.YELLOW, 12));
            }
        }
    }

    public boolean canStartNextWave() {
        return hasNextWave() && !isWaveActive();
    }

    public boolean startNextWave() {
        if (!canStartNextWave()) {
            System.out.println("Wave " + (currentWave + 1) + " em andamento");
            return false;
        }

        currentWave++;
        spawnQueue.clear();
        spawnQueue.addAll(waves.get(currentWave).getEnemyList());

        timeSinceLastSpawn = SPAWN_INTERVAL;

        System.out.println("Wave " + (currentWave + 1) + " começou");
        return true;
    }

    public void update(long t_ms) {
        if (spawnQueue.isEmpty()) return;

        timeSinceLastSpawn += t_ms;

        while (timeSinceLastSpawn >= SPAWN_INTERVAL && !spawnQueue.isEmpty()) {
            spawnOne();
            timeSinceLastSpawn -= SPAWN_INTERVAL;
        }
    }

    private void spawnOne() {
        EnemyType type = spawnQueue.poll();
        if (type == null) return;

        arena.addEnemy(EnemyFactory.createEnemy(type, pathStrategy.getPath()));
    }

    public boolean isWaveActive() {
        return !spawnQueue.isEmpty() || arena.hasEnemiesOnField();
    }

    public boolean hasNextWave() {
        return currentWave + 1 < waves.size();
    }

    public int getCurrentWaveNumber() {
        return currentWave + 1;
    }

    public int getTotalWaves() {
        return waves.size();
    }
}