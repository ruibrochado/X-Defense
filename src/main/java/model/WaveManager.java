package model;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class WaveManager {
    private final Arena arena;

    // configurações da wave
    private int currentWave = -1;
    private final List<Wave> waves;
    private final Queue<EnemyType> spawnQueue;
    private int timeSinceLastSpawn;
    private final int SPAWN_INTERVAL = 1000; // 1 segundo (1000ms) entre inimigos
    private final List<Position> currentPath;

    public WaveManager(Arena arena, List<Position> path) {
        this.arena = arena;
        this.timeSinceLastSpawn = 0;
        this.currentPath = path;

        this.waves = new ArrayList<>();
        this.spawnQueue = new LinkedList<>();

        initWaves();
    }

    private void initWaves(){
        this.waves.add(new Wave()
                .addEnemy(EnemyType.RED,5));
        this.waves.add(new Wave()
                .addEnemy(EnemyType.BLUE,5));
        this.waves.add(new Wave()
                .addEnemy(EnemyType.GREEN,5)
                .addEnemy(EnemyType.GREEN,5));
    }

    public void startNextWave() {
        if(currentWave + 1 <waves.size()){
            currentWave++; // passa para a próxima wave

            Wave wave = waves.get(currentWave);
            spawnQueue.addAll(wave.getEnemyList());

            timeSinceLastSpawn = SPAWN_INTERVAL;

            System.out.println("Wave " + (currentWave+1) + " começou");
        }
    }

    public int getCurrentWaveNumber() {
        return currentWave+1;
    }

    public boolean hasNextWave(){
        return currentWave +1 < waves.size();
    }

    public void update() {
        // se não há inimigos para spawnar não faz nada
        if (spawnQueue.isEmpty()) return;

        // assumir 30 fps todo confirmar com pacheco
        timeSinceLastSpawn += 33;

        if (timeSinceLastSpawn >= SPAWN_INTERVAL) {
            spawnEnemy();
            timeSinceLastSpawn = 0;
        }
    }

    private void spawnEnemy() {
        if(spawnQueue.isEmpty()) return;

        //poll returns first member of the queue
        EnemyType type = spawnQueue.poll();
        Enemy newEnemy = new Enemy(type,currentPath);
        // adiciona inimigo à arena
        arena.addEnemy(newEnemy);
    }

    public boolean isWaveActive() {
        return !spawnQueue.isEmpty() || !arena.getEnemies().isEmpty();
    }
}
