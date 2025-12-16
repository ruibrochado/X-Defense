package model;

public class WaveManager {
    private final Arena arena;

    // configurações da wave
    private int currentWave = 0;
    private int enemiesToSpawn;   // quantos faltam nascer nesta onda
    private int timeSinceLastSpawn;
    private final int SPAWN_INTERVAL = 1000; // 1 segundo (1000ms) entre inimigos

    public WaveManager(Arena arena) {
        this.arena = arena;
        this.enemiesToSpawn = 0;
        this.timeSinceLastSpawn = 0;
    }

    public void startNextWave() {
        currentWave++; // passa para a próxima wave

        // cada wave tem 5 inimigos mais que a outra
        int enemiesInThisWave = currentWave * 5;

        // Chama o startWave
        startWave(enemiesInThisWave);

        System.out.println("Wave " + currentWave + " começou");
    }

    public int getCurrentWaveNumber() {
        return currentWave;
    }

    // começa uma wave com numberofEnemies inimigos
    public void startWave(int numberOfEnemies) {
        this.enemiesToSpawn = numberOfEnemies;
        this.timeSinceLastSpawn = SPAWN_INTERVAL; // Para spawnar o primeiro imediatamente
    }

    public void update() {
        // se não há inimigos para spawnar não faz nada
        if (enemiesToSpawn <= 0) return;

        // Simulação de tempo (assumindo que o jogo roda a ~60fps ou updates fixos)
        // Se o seu loop passa o deltaTime, use-o aqui.
        // Se for fixo, podemos somar uma constante, ex: 1000/FPS (approx 16ms ou 33ms)
        timeSinceLastSpawn += 33; // Assumindo ~30 updates por segundo

        if (timeSinceLastSpawn >= SPAWN_INTERVAL) {
            spawnEnemy();
            timeSinceLastSpawn = 0;
            enemiesToSpawn--;
        }
    }

    private void spawnEnemy() {

        Enemy newEnemy = new Enemy(EnemyType.RED);

        // adiciona inimigo à arena
        arena.addEnemy(newEnemy);
    }

    public boolean isWaveActive() {
        return enemiesToSpawn > 0;
    }
}
