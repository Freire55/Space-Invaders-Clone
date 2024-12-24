package org.example.tests.StatesTests;

import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import org.example.controller.GameOverController;
import org.example.model.Arena;
import org.example.states.GameOverState;
import org.example.viewer.gameover.GameOverViewer;
import org.junit.jupiter.api.*;
import org.mockito.*;

import java.io.IOException;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

class GameOverStateTest {

    @Mock
    private Arena arenaMock;

    @Mock
    private GameOverController controllerMock;

    @Mock
    private GameOverViewer viewerMock;

    @Mock
    private KeyStroke keyStrokeMock;

    @Mock
    private TextGraphics textGraphicsMock;

    private GameOverState gameOverState;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        // Use a wrapper class to inject mocks directly
        gameOverState = createGameOverStateWithMocks();
    }

    /**
     * Uses reflection to inject mock dependencies into the private fields.
     */
    private GameOverState createGameOverStateWithMocks() {
        GameOverState state = new GameOverState(arenaMock);
        try {
            java.lang.reflect.Field controllerField = GameOverState.class.getDeclaredField("controller");
            controllerField.setAccessible(true);
            controllerField.set(state, controllerMock);

            java.lang.reflect.Field viewerField = GameOverState.class.getDeclaredField("viewer");
            viewerField.setAccessible(true);
            viewerField.set(state, viewerMock);
        } catch (NoSuchFieldException | IllegalAccessException e) {
            throw new RuntimeException("Failed to inject mocks into GameOverState", e);
        }
        return state;
    }

    // Test Constructor Initialization
    @Test
    @DisplayName("Constructor initializes dependencies correctly")
    void constructor_InitializesDependencies() {
        assertNotNull(gameOverState, "GameOverState should be initialized");
    }

    // Test handleInput when the game should restart
    @Test
    @DisplayName("HandleInput: Restarts game when controller indicates restart")
    void handleInput_RestartsGameOnControllerSignal() {
        when(controllerMock.shouldRestartGame()).thenReturn(true);

        gameOverState.handleInput(keyStrokeMock);

        verify(controllerMock, times(1)).handleInput(keyStrokeMock);
        verify(arenaMock, times(1)).restartGame();
        assertTrue(gameOverState.shouldTransitionToPlaying(), "Game should transition to PlayingState after restart");
    }

    // Test handleInput when the game should not restart
    @Test
    @DisplayName("HandleInput: Does not restart game when controller does not signal restart")
    void handleInput_DoesNotRestartGameWhenNoSignal() {
        when(controllerMock.shouldRestartGame()).thenReturn(false);

        gameOverState.handleInput(keyStrokeMock);

        verify(controllerMock, times(1)).handleInput(keyStrokeMock);
        verify(arenaMock, never()).restartGame();
        assertFalse(gameOverState.shouldTransitionToPlaying(), "Game should not transition to PlayingState");
    }

    // Test render method
    @Test
    @DisplayName("Render: Delegates rendering to GameOverViewer")
    void render_DelegatesToViewer() throws IOException {
        when(arenaMock.getCols()).thenReturn(140);
        when(arenaMock.getRows()).thenReturn(60);

        gameOverState.render(textGraphicsMock);

        verify(viewerMock, times(1)).draw(textGraphicsMock, 140, 60);
    }

    // Test update method
    @Test
    @DisplayName("Update: Does not perform any operations")
    void update_DoesNothing() {
        assertDoesNotThrow(() -> gameOverState.update(), "Update should not throw any exceptions");
    }

    // Test shouldTransitionToPlaying
    @Test
    @DisplayName("ShouldTransitionToPlaying: Returns correct state")
    void shouldTransitionToPlaying_ReturnsCorrectState() {
        // Initially false
        assertFalse(gameOverState.shouldTransitionToPlaying(), "Should initially not transition to PlayingState");

        // After triggering restart
        when(controllerMock.shouldRestartGame()).thenReturn(true);
        gameOverState.handleInput(keyStrokeMock);

        assertTrue(gameOverState.shouldTransitionToPlaying(), "Should transition to PlayingState after restart");
    }
}
