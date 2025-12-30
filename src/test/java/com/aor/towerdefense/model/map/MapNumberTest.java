package com.aor.towerdefense.model.map;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class MapNumberTest {

    @Test
    void gettersReturnStableConfig() {
        assertNotNull(MapNumber.MAP1.getResourcePath());
        assertFalse(MapNumber.MAP2.getForbiddenRgb().isEmpty());

        assertTrue(MapNumber.MAP1.getStartingCoins() > 0);
        assertTrue(MapNumber.MAP1.getStartingBaseHp() > 0);
    }
}
