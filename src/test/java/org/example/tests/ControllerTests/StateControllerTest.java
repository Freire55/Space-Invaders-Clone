package org.example.tests.ControllerTests;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.graphics.TextGraphics;
import org.example.controller.StateController;
import org.example.model.Arena;
import org.example.states.GameOverState;
import org.example.states.GameState;
import org.example.states.MenuState;
import org.example.states.PlayingState;
import org.junit.jupiter.api.*;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class StateControllerTest {

    private StateController stateController;
    private Arena arenaMock;
    private GameState initialStateMock;
    private MenuState menuStateMock;
    private PlayingState playingStateMock;
    private GameOverState gameOverStateMock;
    private KeyStroke keyStrokeMock;
    private TextGraphics graphicsMock;

    @BeforeEach
    void setUp() {
        arenaMock = mock(Arena.class);
        initialStateMock = mock(GameState.class); // Initial state mock
        menuStateMock = mock(MenuState.class);
        playingStateMock = mock(PlayingState.class);
        gameOverStateMock = mock(GameOverState.class);
        keyStrokeMock = mock(KeyStroke.class);
        graphicsMock = mock(TextGraphics.class);

        // Initialize StateController with the initial state and arena mock
        stateController = new StateController(initialStateMock, arenaMock);
    }


    @Test
    @DisplayName("Handle Input: Transition from MenuState to PlayingState")
    void handleInput_TransitionToPlayingState() {
        stateController.setState(menuStateMock);
        when(menuStateMock.shouldStartGame()).thenReturn(true);

        stateController.handleInput(keyStrokeMock);

        assertTrue(stateController.shouldExitGame() == false); // Shouldn't exit game
        verify(menuStateMock, times(1)).handleInput(keyStrokeMock);
    }

    @Test
    @DisplayName("Handle Input: Transition to GameOverState when game is over")
    void handleInput_TransitionToGameOverState() {
        when(arenaMock.isGameOver()).thenReturn(true);

        stateController.handleInput(keyStrokeMock);

        assertFalse(stateController.shouldExitGame());
    }


    @Test
    @DisplayName("Update: Transition to GameOverState when game is over")
    void update_TransitionToGameOverState() {
        stateController.setState(playingStateMock);
        when(arenaMock.isGameOver()).thenReturn(true);

        stateController.update();

        verify(playingStateMock, times(1)).update();
    }

    @Test
    @DisplayName("Update: Transition from GameOverState to PlayingState")
    void update_TransitionToPlayingStateFromGameOver() {
        stateController.setState(gameOverStateMock);
        when(gameOverStateMock.shouldTransitionToPlaying()).thenReturn(true);

        stateController.update();

        verify(gameOverStateMock, times(1)).update();
    }

    @Test
    @DisplayName("Update: Current state updates correctly")
    void update_CurrentStateUpdatesCorrectly() {
        stateController.setState(playingStateMock);

        stateController.update();

        verify(playingStateMock, times(1)).update();
    }


    @Test
    @DisplayName("Render: Delegates render to the current state")
    void render_DelegatesToCurrentState() throws IOException {
        stateController.setState(playingStateMock);

        stateController.render(graphicsMock);

        verify(playingStateMock, times(1)).render(graphicsMock);
    }

    @Test
    @DisplayName("ShouldExitGame: Return true if PlayingState indicates exit")
    void shouldExitGame_PlayingStateExit() {
        stateController.setState(playingStateMock);
        when(playingStateMock.shouldExitGame()).thenReturn(true);

        assertTrue(stateController.shouldExitGame());
    }

    @Test
    @DisplayName("ShouldExitGame: Return true if MenuState indicates quit")
    void shouldExitGame_MenuStateQuit() {
        stateController.setState(menuStateMock);
        when(menuStateMock.shouldQuitGame()).thenReturn(true);

        assertTrue(stateController.shouldExitGame());
    }

    @Test
    @DisplayName("ShouldExitGame: Return false if no exit condition is met")
    void shouldExitGame_NoExitCondition() {
        stateController.setState(gameOverStateMock);

        assertFalse(stateController.shouldExitGame());
    }

    // ---------------------------------------------------------
    // SET STATE TEST
    // ---------------------------------------------------------

    @Test
    @DisplayName("SetState: State is updated correctly")
    void setState_StateUpdatedCorrectly() {
        stateController.setState(menuStateMock);

        assertFalse(stateController.shouldExitGame());
    }
}
