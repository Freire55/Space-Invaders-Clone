package org.example.model.GuiTests;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.screen.Screen;
import org.example.gui.TerminalGUI;
import org.junit.jupiter.api.*;
import org.mockito.*;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class TerminalGUITest {

    private TerminalGUI terminalGUI;
    private Screen screenMock;

    @BeforeEach
    void setUp() throws IOException {
        MockitoAnnotations.openMocks(this);
        screenMock = mock(Screen.class);
        terminalGUI = new TerminalGUI(screenMock);
    }

    // ---------------------------------------------------------
    // TEST REFRESH METHOD
    // ---------------------------------------------------------
    @Test
    @DisplayName("refresh: Calls refresh on the screen")
    void refresh_ShouldCallRefreshOnScreen() throws IOException {
        terminalGUI.refresh();
        verify(screenMock, times(1)).refresh();
    }

    // ---------------------------------------------------------
    // TEST CLEAR METHOD
    // ---------------------------------------------------------
    @Test
    @DisplayName("clear: Calls clear on the screen")
    void clear_ShouldCallClearOnScreen() throws IOException {
        terminalGUI.clear();
        verify(screenMock, times(1)).clear();
    }

    // ---------------------------------------------------------
    // TEST POLLINPUT METHOD
    // ---------------------------------------------------------
    @Test
    @DisplayName("pollInput: Returns KeyStroke from screen")
    void pollInput_ShouldReturnKeyStroke() throws IOException {
        KeyStroke mockKeyStroke = mock(KeyStroke.class);
        when(screenMock.pollInput()).thenReturn(mockKeyStroke);

        KeyStroke result = terminalGUI.pollInput();

        assertEquals(mockKeyStroke, result);
        verify(screenMock, times(1)).pollInput();
    }

    @Test
    @DisplayName("pollInput: Handles IOException gracefully")
    void pollInput_ShouldHandleIOException() throws IOException {
        when(screenMock.pollInput()).thenThrow(new IOException("Screen error"));

        assertThrows(IOException.class, () -> terminalGUI.pollInput());
        verify(screenMock, times(1)).pollInput();
    }

    // ---------------------------------------------------------
    // TEST INHERITED BEHAVIOR FROM GUI
    // ---------------------------------------------------------
    @Test
    @DisplayName("close: Calls stopScreen on screen safely")
    void close_ShouldStopScreenSafely() throws IOException {
        terminalGUI.close();
        verify(screenMock, times(1)).stopScreen();
    }
}
