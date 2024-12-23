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

    // -------------------------------------------------
    // ✅ Draw Method Tests
    // -------------------------------------------------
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
    void processInput_StopsGameOnGameOver() {
        when(arenaMock.isGameOver()).thenReturn(true);

        game.processInput(keyStrokeMock);

        verify(stateControllerMock, times(1)).handleInput(keyStrokeMock);
        assertDoesNotThrow(() -> game.run(), "Game should stop when arena is game over.");
    }

    @Test
    @DisplayName("ProcessInput: Stops Game When StateController Requests Exit")
    void processInput_StopsGameOnExitRequest() {
        when(arenaMock.isGameOver()).thenReturn(false);
        when(stateControllerMock.shouldExitGame()).thenReturn(true);

        game.processInput(keyStrokeMock);

        verify(stateControllerMock, times(1)).handleInput(keyStrokeMock);
        assertDoesNotThrow(() -> game.run(), "Game should stop when StateController requests exit.");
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
        // Arrange
        when(guiMock.pollInput()).thenReturn(keyStrokeMock).thenReturn(null);
        when(keyStrokeMock.getKeyType()).thenReturn(KeyType.Character);
        when(keyStrokeMock.getCharacter()).thenReturn(' ');
        when(guiMock.getScreen()).thenReturn(screenMock);
        when(screenMock.newTextGraphics()).thenReturn(textGraphicsMock);

        // Force the update condition
        long initialTime = System.nanoTime();
        game.lastUpdateTime = initialTime - game.UPDATE_INTERVAL;

        // Act
        game.run();

        // Assert
        verify(stateControllerMock, times(1)).handleInput(keyStrokeMock);
        verify(stateControllerMock, times(1)).update();
        verify(stateControllerMock, atLeastOnce()).render(textGraphicsMock);
        verify(guiMock, atLeastOnce()).refresh();
        verify(guiMock, atLeastOnce()).clear();
    }

    @Test
    @DisplayName("Run: Stops Game When Test Mode is Enabled")
    void run_StopsInTestMode() throws IOException {
        when(guiMock.pollInput()).thenReturn(null);
        when(arenaMock.isGameOver()).thenReturn(false);

        game.run();

        assertDoesNotThrow(() -> game.run(), "Game should exit safely in test mode.");
    }

    @Test
    @DisplayName("Run: Handles IOException During PollInput")
    void run_HandlesIOExceptionDuringPollInput() throws IOException {
        when(guiMock.pollInput()).thenThrow(new IOException("Test Exception"));

        assertThrows(IOException.class, () -> game.run(), "IOException should propagate if pollInput fails.");
    }

    @AfterEach
    void tearDown() {
        System.clearProperty("testMode");
    }
}
