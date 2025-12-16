package model;

import java.util.ArrayList;
import java.util.List;

public class Arena {
    private final int width;
    private final int height;
    private List<Enemy> enemies;
    private int damageTakenThisFrame = 0;

    public Arena(int width, int height) {
        this.width = width;
        this.height = height;
        this.enemies = new ArrayList<>();
    }

    public int getDamageTakenThisFrame() {
        return damageTakenThisFrame;
    }

    public void update(long time) {
        damageTakenThisFrame = 0; // dá "reset" ao contador de dano do frame

        // mover Inimigos
        for (Enemy enemy : enemies) {
            enemy.move();
        }

        // remove se o inimigo:
        enemies.removeIf(enemy -> {
            //já chegou ao fim e deu dano
            if (enemy.hasReachedEnd()) {
                damageTakenThisFrame += enemy.getHealth(); // inimigo dá dano
                return true; // remove o inimigo da lista
            }
            //já morreu
            if (enemy.isDead()) {
                // todo adicionar coins quando matar inimigo
                return true; //remove da lista
            }
            return false; // mantém inimigo
        });
    }

    public void addEnemy(Enemy enemy) {
        enemies.add(enemy);
    }

    public List<Enemy> getEnemies() {
        return enemies;
    }
}
