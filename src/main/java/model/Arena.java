package model;

import model.enemy.Enemy;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Arena {
    private final int width;
    private final int height;
    private List<Enemy> enemies;
    private int damageTakenThisFrame = 0;
    private int coinsEarnedThisFrame = 0;

    public Arena(int width, int height) {
        this.width = width;
        this.height = height;
        this.enemies = new ArrayList<>();
    }

    public void addEnemy(Enemy enemy) {
        if (enemy != null) enemies.add(enemy);
    }

    public List<Enemy> getEnemiesSnapshot() {
        return Collections.unmodifiableList(enemies);
    }

    public boolean hasEnemiesOnField() { return !enemies.isEmpty();}

    public void moveEnemies(long time_ms) {
        for (Enemy enemy : enemies) {
            enemy.move(time_ms);
        }
    }

    public void  cleanupAndComputeFrameResult(){
        damageTakenThisFrame = 0; // dá "reset" ao contador de dano do frame
        coinsEarnedThisFrame = 0; // dá "reset" ao contador de moedas do frame

        // remove se o inimigo:
        enemies.removeIf(enemy -> {
            //já chegou ao fim e deu dano
            if (enemy.hasReachedEnd()) {
                damageTakenThisFrame += enemy.getHealth(); // inimigo dá dano
                return true; // remove o inimigo da lista
            }
            //já morreu
            if (!enemy.isAlive()) {
                //adicionar moedas
                coinsEarnedThisFrame += enemy.getType().getReward();
                return true; //remove da lista
            }
            return false; // mantém inimigo
        });
    }

    public int getDamageTakenThisFrame() { return damageTakenThisFrame;}

    public int getCoinsEarnedThisFrame() { return coinsEarnedThisFrame;}
}
