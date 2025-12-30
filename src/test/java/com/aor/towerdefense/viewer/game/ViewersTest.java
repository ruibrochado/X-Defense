package com.aor.towerdefense.viewer.game;

import com.aor.towerdefense.model.Position;
import com.aor.towerdefense.model.enemy.Enemy;
import com.aor.towerdefense.model.enemy.EnemyType;
import com.aor.towerdefense.model.tower.Tower;
import com.aor.towerdefense.model.tower.TowerFactory;
import com.aor.towerdefense.model.tower.TowerType;
import com.aor.towerdefense.testutil.FakeGUI;
import com.aor.towerdefense.viewer.Color;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ViewersTest {

    @Test
    void enemyViewerDrawsXWithCorrectColor() {
        FakeGUI gui = new FakeGUI(100, 50);
        EnemyViewer v = new EnemyViewer();

        Enemy e = new Enemy(EnemyType.BLUE, List.of(new Position(3, 3)));
        v.draw(gui, e);

        assertEquals(1, gui.drawChars.size());
        assertEquals('X', gui.drawChars.get(0).c());
        assertEquals(Color.BLUE, gui.drawChars.get(0).color());
    }

    @Test
    void towerViewerDrawsExpectedSymbolAndColor() {
        FakeGUI gui = new FakeGUI(100, 50);
        TowerViewer v = new TowerViewer();

        Tower t = new TowerFactory().create(TowerType.AOE, new Position(7, 8));
        v.draw(gui, t);

        assertEquals(1, gui.drawChars.size());
        assertEquals('A', gui.drawChars.get(0).c());
        assertEquals(Color.CYAN, gui.drawChars.get(0).color());
        assertEquals(new Position(7, 8), gui.drawChars.get(0).pos());
    }

    @Test
    void rangeOverlayDrawsWithinCircle() {
        FakeGUI gui = new FakeGUI(10, 10);
        RangeOverlayViewer rov = new RangeOverlayViewer();

        rov.draw(gui, 5, 5, new Position(2, 2), 1, Color.GREY);

        assertEquals(5, gui.drawTexts.size());
        assertTrue(gui.drawTexts.stream().anyMatch(t -> t.pos().equals(new Position(2, 2))));
        assertTrue(gui.drawTexts.stream().allMatch(t -> t.bg() == Color.GREY));
    }
}
