package org.example.model.ControllerTests;

import com.github.stefanbirkner.systemlambda.SystemLambda;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import org.example.model.Arena;
import org.example.controller.GameOverController;
import org.junit.jupiter.api.*;
import org.mockito.*;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

class GameOverControllerTest {

    @Mock
    private Arena arena;

    private GameOverController controller;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        controller = new GameOverController(arena);
    }

    @Test
    @DisplayName("HandleInput: Restart Game on Space Key")
    void handleInput_RestartGame() {
        KeyStroke key = mock(KeyStroke.class);
        when(key.getKeyType()).thenReturn(KeyType.Character);
        when(key.getCharacter()).thenReturn(' ');

        controller.handleInput(key);

        assertTrue(controller.shouldRestartGame(), "Game should restart when space is pressed.");
    }


    @Test
    @DisplayName("HandleInput: Invalid Key Does Nothing")
    void handleInput_InvalidKey() {
        KeyStroke key = mock(KeyStroke.class);
        when(key.getKeyType()).thenReturn(KeyType.ArrowUp);

        controller.handleInput(key);

        assertFalse(controller.shouldRestartGame(), "Invalid key should not trigger restart.");
    }

    @Test
    @DisplayName("HandleInput: Null Key Does Nothing")
    void handleInput_NullKey() {
        controller.handleInput(null);

        assertFalse(controller.shouldRestartGame(), "Null key should not trigger restart.");
    }

    @Test
    @DisplayName("ShouldRestartGame: Default State")
    void shouldRestartGame_Default() {
        assertFalse(controller.shouldRestartGame(), "Game should not restart by default.");
    }
}
