package org.example.tests;

import org.example.Game;
import org.example.controller.StateController;
import org.example.gui.TerminalGUI;
import org.example.model.Arena;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.screen.Screen;
import org.junit.jupiter.api.*;
import org.mockito.*;

import java.io.IOException;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

class GameTest {

    @Mock private TerminalGUI guiMock;
    @Mock private Arena arenaMock;
    @Mock private StateController stateControllerMock;
    @Mock private KeyStroke keyStrokeMock;
    @Mock private Screen screenMock;
    @Mock private TextGraphics textGraphicsMock;

    private Game game;

    @BeforeEach
    void setUp() throws IOException {
        MockitoAnnotations.openMocks(this);

        when(guiMock.getScreen()).thenReturn(screenMock);
        when(screenMock.newTextGraphics()).thenReturn(textGraphicsMock);

        game = new Game(guiMock, arenaMock, stateControllerMock);
        System.setProperty("testMode", "true");
    }

    @Test
    @DisplayName("Game Initialization: Constructor Works")
    void gameInitialization() {
        assertNotNull(game, "Game should initialize properly with valid dependencies.");
    }

    @Test
    @DisplayName("Draw: Calls GUI Methods Correctly")
    void draw_CallsGUIMethodsCorrectly() throws IOException {
        game.run();

        verify(guiMock, atLeastOnce()).clear();
        verify(stateControllerMock, atLeastOnce()).render(any(TextGraphics.class));
        verify(guiMock, atLeastOnce()).refresh();
    }

    @Test
    @DisplayName("Draw: Handles IOException Gracefully")
    void draw_HandlesIOException() throws IOException {
        doThrow(new IOException("Test Exception")).when(guiMock).clear();

        assertThrows(IOException.class, () -> game.run(), "IOException should propagate if GUI fails to draw.");
    }

    @Test
    @DisplayName("ProcessInput: Delegates Input to StateController")
    void processInput_DelegatesToStateController() {
        when(arenaMock.isGameOver()).thenReturn(false);
        game.processInput(keyStrokeMock);

        verify(stateControllerMock, times(1)).handleInput(keyStrokeMock);
    }

    @Test
    @DisplayName("ProcessInput: Stops Game When Arena is GameOver")
    void processInput_StopsGameOnGameOver() throws IOException {
        when(arenaMock.isGameOver()).thenReturn(true);

        game.processInput(keyStrokeMock);

        verify(stateControllerMock, times(1)).handleInput(keyStrokeMock);
        verify(guiMock, times(1)).close(); // Ensure GUI is closed via stop()
    }

    @Test
    @DisplayName("ProcessInput: Stops Game When StateController Requests Exit")
    void processInput_StopsGameOnExitRequest() throws IOException {
        when(arenaMock.isGameOver()).thenReturn(false);
        when(stateControllerMock.shouldExitGame()).thenReturn(true);

        game.processInput(keyStrokeMock);

        verify(stateControllerMock, times(1)).handleInput(keyStrokeMock);
        verify(guiMock, times(1)).close(); // Ensure GUI is closed via stop()
    }

    @Test
    @DisplayName("Stop: Safely Stops the Game and Closes GUI")
    void stop_SafelyClosesGUI() throws IOException {
        game.stop();
        verify(guiMock, times(1)).close();
    }

    @Test
    @DisplayName("Stop: Handles IOException Gracefully")
    void stop_HandlesIOExceptionGracefully() throws IOException {
        doThrow(new IOException("Test Exception")).when(guiMock).close();

        assertDoesNotThrow(() -> game.stop(), "Stop should handle IOException gracefully.");
    }

    @Test
    @DisplayName("Run: Handles keystroke input correctly and updates state")
    void run_HandlesKeystrokeInputCorrectly() throws IOException {
        when(guiMock.pollInput()).thenReturn(keyStrokeMock).thenReturn(null);
        when(keyStrokeMock.getKeyType()).thenReturn(KeyType.Character);

        long initialTime = System.nanoTime();
        game.lastUpdateTime = initialTime - game.UPDATE_INTERVAL;

        game.run();

        verify(stateControllerMock, times(1)).handleInput(keyStrokeMock);
        verify(stateControllerMock, times(1)).update();
        verify(guiMock, atLeastOnce()).refresh();
    }

    @Test
    @DisplayName("Run: Updates State When Interval is Met")
    void run_UpdatesWhenIntervalMet() throws IOException {
        game.lastUpdateTime = System.nanoTime() - game.UPDATE_INTERVAL;

        when(guiMock.pollInput()).thenReturn(null);

        game.run();

        verify(stateControllerMock, atLeastOnce()).update();
    }

    @Test
    @DisplayName("Run: Does Not Update State Before Interval")
    void run_DoesNotUpdateBeforeInterval() throws IOException {
        game.lastUpdateTime = System.nanoTime();

        when(guiMock.pollInput()).thenReturn(null);

        game.run();

        verify(stateControllerMock, never()).update();
    }

    @Test
    @DisplayName("Run: Stops Game When Test Mode is Enabled")
    void run_StopsInTestMode() throws IOException {
        System.setProperty("testMode", "true");
        when(guiMock.pollInput()).thenReturn(null);
        game.lastUpdateTime = System.nanoTime() - game.UPDATE_INTERVAL;

        game.run();

        verify(guiMock, atMostOnce()).refresh();
        verify(stateControllerMock, atMostOnce()).update();
        verify(guiMock, atMostOnce()).clear();
    }


    @Test
    @DisplayName("Run: Handles IOException During PollInput")
    void run_HandlesIOExceptionDuringPollInput() throws IOException {
        when(guiMock.pollInput()).thenThrow(new IOException("Test Exception"));

        assertThrows(IOException.class, () -> game.run(), "IOException should propagate if pollInput fails.");
    }

    @Test
    @DisplayName("Main: Initializes Game Without Errors")
    void main_InitializesGameWithoutErrors() {
        assertDoesNotThrow(() -> Game.main(new String[]{}), "Main method should run without exceptions.");
    }

    @AfterEach
    void tearDown() {
        System.clearProperty("testMode");
    }
}
