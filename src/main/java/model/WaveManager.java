package model;

import model.enemy.Enemy;
import model.enemy.EnemyType;
import model.map.route.strategy.PathStrategy;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class WaveManager {
    private final Arena arena;
    private final PathStrategy pathStrategy;

    private int currentWave = -1;
    private final List<Wave> waves;
    private final Queue<EnemyType> spawnQueue;
    private double timeSinceLastSpawn = 0;
    private final long SPAWN_INTERVAL = 1000;

    public WaveManager(Arena arena, PathStrategy strategy) {
        this.arena = arena;
        this.pathStrategy = strategy;
        this.waves = new ArrayList<>();
        this.spawnQueue = new LinkedList<>();

        initWaves();
    }

    private void initWaves(){
        this.waves.add(new Wave().addEnemy(EnemyType.RED,5));
        this.waves.add(new Wave().addEnemy(EnemyType.BLUE,5));
        this.waves.add(new Wave().addEnemy(EnemyType.GREEN,5).addEnemy(EnemyType.YELLOW,5));
    }

    public boolean canStartNextWave() {
        return hasNextWave() && !isWaveActive();
    }

    public boolean startNextWave() {
        if (!canStartNextWave()) {
            System.out.println("Wave " + (currentWave+1) + " em andamento");
            return false;
        }

        currentWave++;
        spawnQueue.clear();
        spawnQueue.addAll(waves.get(currentWave).getEnemyList());

        timeSinceLastSpawn = SPAWN_INTERVAL;

        System.out.println("Wave " + (currentWave+1) + " começou");
        return true;
    }

    public void update(double t_ms) {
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

        arena.addEnemy(new Enemy(type, pathStrategy.getPath()));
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