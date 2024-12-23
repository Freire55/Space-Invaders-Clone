package org.example.tests.GuiTests;

import com.googlecode.lanterna.screen.Screen;
import org.example.gui.GUI;
import org.junit.jupiter.api.*;
import org.mockito.*;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class GUITest {

    private GUI gui;
    private Screen screenMock;

    @BeforeEach
    void setUp() throws IOException {
        MockitoAnnotations.openMocks(this);
        screenMock = mock(Screen.class);
        gui = new GUI(screenMock);
    }

    // ---------------------------------------------------------
    // TEST GETSCREEN
    // ---------------------------------------------------------
    @Test
    @DisplayName("getScreen: Returns Screen Object")
    void getScreen_ShouldReturnScreen() {
        Screen retrievedScreen = gui.getScreen();
        assertEquals(screenMock, retrievedScreen, "getScreen should return the mocked screen.");
    }

    // ---------------------------------------------------------
    // TEST CLOSE METHOD
    // ---------------------------------------------------------
    @Test
    @DisplayName("close: Stops the screen safely when not null")
    void close_ShouldStopScreenWhenNotNull() throws IOException {
        gui.close();
        verify(screenMock, times(1)).stopScreen();
    }

    @Test
    @DisplayName("close: Handles null screen gracefully")
    void close_ShouldHandleNullScreen() throws IOException {
        GUI nullScreenGUI = new GUI((Screen) null);
        assertDoesNotThrow(() -> nullScreenGUI.close(), "close should handle null screen gracefully.");
    }
}
