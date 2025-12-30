package com.aor.towerdefense.audio;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AudioManagerTest {

    @Test
    void setVolume_clampsToRange0to100() {
        AudioManager audio = new AudioManager();

        audio.setVolume(-10);
        assertEquals(0, audio.getVolume());

        audio.setVolume(150);
        assertEquals(100, audio.getVolume());
    }

    @Test
    void stop_withNullClip_doesNotThrow() {
        AudioManager audio = new AudioManager();
        assertDoesNotThrow(audio::stop);
    }

    @Test
    void playLoop_withMissingResource_throwsIllegalStateException() {
        AudioManager audio = new AudioManager();

        IllegalStateException ex = assertThrows(
                IllegalStateException.class,
                () -> audio.playLoop("/__definitely_not_existing_audio__.wav")
        );

        assertTrue(ex.getMessage().contains("Failed to play audio"));

        assertNotNull(ex.getCause());
        assertTrue(ex.getCause() instanceof IllegalStateException);
        assertTrue(ex.getCause().getMessage().contains("Resource not found"));
    }
}
