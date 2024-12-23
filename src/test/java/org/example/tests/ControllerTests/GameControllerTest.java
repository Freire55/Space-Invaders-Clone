package org.example.tests.ControllerTests;

import org.example.model.Arena;
import org.example.controller.GameController;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import org.junit.jupiter.api.*;
import org.mockito.*;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

class GameControllerTest {

    @Mock
    private Arena arena;

    private GameController controller;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        controller = new GameController(arena);
    }

    @Test
    @DisplayName("HandleInput: Move Ship Left")
    void handleInput_MoveLeft() {
        KeyStroke key = mock(KeyStroke.class);
        when(key.getKeyType()).thenReturn(KeyType.ArrowLeft);

        controller.handleInput(key);

        verify(arena, times(1)).moveShipLeft();
    }

    @Test
    @DisplayName("HandleInput: Move Ship Right")
    void handleInput_MoveRight() {
        KeyStroke key = mock(KeyStroke.class);
        when(key.getKeyType()).thenReturn(KeyType.ArrowRight);

        controller.handleInput(key);

        verify(arena, times(1)).moveShipRight();
    }

    @Test
    @DisplayName("HandleInput: Shoot Bullet - Within Cooldown")
    void handleInput_ShootBullet_WithinCooldown() {
        KeyStroke key = mock(KeyStroke.class);
        when(key.getKeyType()).thenReturn(KeyType.Character);
        when(key.getCharacter()).thenReturn(' ');

        controller.handleInput(key);
        verify(arena, times(1)).shootBullet();

        controller.handleInput(key);
        verify(arena, times(1)).shootBullet();
    }

    @Test
    @DisplayName("HandleInput: Shoot Bullet - After Cooldown")
    void handleInput_ShootBullet_AfterCooldown() throws InterruptedException {
        KeyStroke key = mock(KeyStroke.class);
        when(key.getKeyType()).thenReturn(KeyType.Character);
        when(key.getCharacter()).thenReturn(' ');

        controller.handleInput(key); // First shoot
        verify(arena, times(1)).shootBullet();

        Thread.sleep(600);
        controller.handleInput(key);
        verify(arena, times(2)).shootBullet();
    }

    @Test
    @DisplayName("HandleInput: Exit Game with 'q'")
    void handleInput_ExitGame() {
        KeyStroke key = mock(KeyStroke.class);
        when(key.getKeyType()).thenReturn(KeyType.Character);
        when(key.getCharacter()).thenReturn('q');

        controller.handleInput(key);

        assertTrue(controller.shouldExitGame());
    }

    @Test
    @DisplayName("HandleInput: Invalid Key")
    void handleInput_InvalidKey() {
        KeyStroke key = mock(KeyStroke.class);
        when(key.getKeyType()).thenReturn(KeyType.Escape);

        controller.handleInput(key);

        verifyNoInteractions(arena);
    }

    @Test
    @DisplayName("ShouldExitGame: Default State")
    void shouldExitGame_Default() {
        assertFalse(controller.shouldExitGame());
    }

    @Test
    @DisplayName("Update: Verify Arena Update Called")
    void update_ArenaUpdate() {
        controller.update();

        verify(arena, times(1)).update();
    }

    @Test
    @DisplayName("HandleInput: Null KeyStroke")
    void handleInput_NullKey() {
        controller.handleInput(null);

        verifyNoInteractions(arena);
    }
}
