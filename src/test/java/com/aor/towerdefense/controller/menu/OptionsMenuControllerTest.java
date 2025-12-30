package com.aor.towerdefense.controller.menu;

import com.aor.towerdefense.testutil.StubAudioService;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class OptionsMenuControllerTest {

    @Test
    void clampsVolumeAndDelegatesToAudioService() {
        StubAudioService audio = new StubAudioService(40);
        OptionsMenuController c = new OptionsMenuController(audio);

        assertEquals(40, c.getVolume());

        c.setVolume(200);
        assertEquals(100, c.getVolume());
        assertEquals(100, audio.getVolume());

        c.setVolume(-50);
        assertEquals(0, c.getVolume());
        assertEquals(0, audio.getVolume());
    }

    @Test
    void increaseChangesVolumeByOneAndUpdatesAudio() {
        StubAudioService audio = new StubAudioService(0);
        OptionsMenuController c = new OptionsMenuController(audio);

        c.increase();
        assertEquals(1, c.getVolume());
        assertEquals(1, audio.getVolume());

        c.setVolume(100);
        c.increase();
        assertEquals(100, c.getVolume());
        assertEquals(100, audio.getVolume());
    }

    @Test
    void decreaseFromPositiveDecrementsAndUpdatesAudio() {
        StubAudioService audio = new StubAudioService(10);
        OptionsMenuController c = new OptionsMenuController(audio);

        c.decrease();

        assertEquals(9, c.getVolume());
        assertEquals(9, audio.getVolume());
    }

    @Test
    void decreaseAtZeroStaysAtZeroAndUpdatesAudio() {
        StubAudioService audio = new StubAudioService(0);
        OptionsMenuController c = new OptionsMenuController(audio);

        c.decrease();

        assertEquals(0, c.getVolume());
        assertEquals(0, audio.getVolume());
    }
}
