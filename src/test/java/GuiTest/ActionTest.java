import com.aor.towerdefense.gui.GUI;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

public class ActionTest {
    @Test
    public void testEnumValuesExistence() {
        for (GUI.ACTION action : GUI.ACTION.values()) {
            assertNotNull(action);
        }
    }
}
