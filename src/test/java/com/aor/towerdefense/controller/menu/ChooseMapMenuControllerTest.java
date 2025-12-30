package com.aor.towerdefense.controller.menu;

import com.aor.towerdefense.model.map.MapNumber;
import com.aor.towerdefense.states.Navigator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class ChooseMapMenuControllerTest {

    private Navigator navigator;
    private ChooseMapMenuController controller;

    @BeforeEach
    void setUp() {
        navigator = mock(Navigator.class);
        controller = new ChooseMapMenuController(navigator);
    }

    @Test
    void isCompletedReturnsTrueWhenNavigatorSaysCompleted() {
        when(navigator.isMapCompleted(MapNumber.MAP1)).thenReturn(true);

        assertTrue(controller.isCompleted(MapNumber.MAP1));

        verify(navigator, times(1)).isMapCompleted(MapNumber.MAP1);
        verifyNoMoreInteractions(navigator);
    }

    @Test
    void isCompletedReturnsFalseWhenNavigatorSaysNotCompleted() {
        when(navigator.isMapCompleted(MapNumber.MAP2)).thenReturn(false);

        assertFalse(controller.isCompleted(MapNumber.MAP2));

        verify(navigator, times(1)).isMapCompleted(MapNumber.MAP2);
        verifyNoMoreInteractions(navigator);
    }

    @Test
    void onSelectMapStartsSelectedMap() {
        controller.onSelectMap(MapNumber.MAP3);

        verify(navigator, times(1)).startMap(MapNumber.MAP3);
        verifyNoMoreInteractions(navigator);
    }

    @Test
    void constructorRejectsNullNavigator() {
        assertThrows(NullPointerException.class, () -> new ChooseMapMenuController(null));
    }
}
