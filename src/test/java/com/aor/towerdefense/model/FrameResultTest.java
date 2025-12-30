package com.aor.towerdefense.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class FrameResultTest {

    @Test
    void noneHasNeutralValues() {
        FrameResult r = FrameResult.none();
        assertEquals(0, r.coinsEarned());
        assertEquals(0, r.damageToBase());
        assertFalse(r.baseDestroyed());
        assertFalse(r.victory());
    }

    @Test
    void recordStoresValues() {
        FrameResult r = new FrameResult(5, 2, true, false);
        assertEquals(5, r.coinsEarned());
        assertEquals(2, r.damageToBase());
        assertTrue(r.baseDestroyed());
        assertFalse(r.victory());
    }
}
