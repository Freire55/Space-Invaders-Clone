package org.example.tests.StatesTests;

import org.example.model.Arena;
import org.example.controller.GameController;
import org.example.states.PlayingState;
import org.example.viewer.game.GameViewer;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.graphics.TextGraphics;

import org.junit.jupiter.api.*;
import org.mockito.*;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

class PlayingStateTest {

    @Mock
    private Arena arenaMock;

    @Mock
    private GameController controllerMock;

    @Mock
    private GameViewer viewerMock;

    @Mock
    private KeyStroke keyStrokeMock;

    @Mock
    private TextGraphics textGraphicsMock;

    private PlayingState playingState;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        playingState = createPlayingStateWithMocks();
    }

    /**
     * Uses reflection to inject mock dependencies into the private fields.
     */
    private PlayingState createPlayingStateWithMocks() {
        PlayingState state = new PlayingState(arenaMock);
        try {
            java.lang.reflect.Field controllerField = PlayingState.class.getDeclaredField("controller");
            controllerField.setAccessible(true);
            controllerField.set(state, controllerMock);

            java.lang.reflect.Field viewerField = PlayingState.class.getDeclaredField("viewer");
            viewerField.setAccessible(true);
            viewerField.set(state, viewerMock);
        } catch (NoSuchFieldException | IllegalAccessException e) {
            throw new RuntimeException("Failed to inject mocks into PlayingState", e);
        }
        return state;
    }

    @Test
    @DisplayName("Constructor initializes dependencies correctly")
    void constructor_InitializesDependencies() {
        assertNotNull(playingState, "PlayingState should be initialized correctly");
    }

    @Test
    @DisplayName("HandleInput: Delegates input handling to GameController")
    void handleInput_DelegatesToController() {
        playingState.handleInput(keyStrokeMock);

        verify(controllerMock, times(1)).handleInput(keyStrokeMock);
    }

    @Test
    @DisplayName("Update: Updates arena and does not set game over if not finished")
    void update_UpdatesArenaWithoutGameOver() {
        when(arenaMock.isGameOver()).thenReturn(false);

        playingState.update();

        verify(arenaMock, times(1)).update();
        verify(arenaMock, never()).setGameOver(true);
    }

    @Test
    @DisplayName("Update: Updates arena and sets game over when finished")
    void update_UpdatesArenaWithGameOver() {
        when(arenaMock.isGameOver()).thenReturn(true);

        playingState.update();

        verify(arenaMock, times(1)).update();
        verify(arenaMock, times(1)).setGameOver(true);
    }

    @Test
    @DisplayName("Render: Delegates rendering to GameViewer")
    void render_DelegatesToViewer() {
        playingState.render(textGraphicsMock);

        verify(viewerMock, times(1)).draw(textGraphicsMock);
    }

    @Test
    @DisplayName("ShouldExitGame: Returns controller's exit game status")
    void shouldExitGame_ReturnsControllerState() {
        when(controllerMock.shouldExitGame()).thenReturn(true);

        boolean result = playingState.shouldExitGame();

        assertTrue(result, "Should return true when controller indicates exit game");
        verify(controllerMock, times(1)).shouldExitGame();

        when(controllerMock.shouldExitGame()).thenReturn(false);

        result = playingState.shouldExitGame();

        assertFalse(result, "Should return false when controller does not indicate exit game");
        verify(controllerMock, times(2)).shouldExitGame();
    }
}
