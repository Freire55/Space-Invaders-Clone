package org.example.tests.ControllerTests;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import org.example.controller.MenuController;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class MenuControllerTest {

    private MenuController controller;
    private KeyStroke keyStroke;

    @BeforeEach
    void setUp() {
        controller = new MenuController();
        keyStroke = mock(KeyStroke.class);
    }

    @Test
    @DisplayName("HandleInput: Start Game on '1' Key")
    void handleInput_StartGame() {

        when(keyStroke.getKeyType()).thenReturn(KeyType.Character);
        when(keyStroke.getCharacter()).thenReturn('1');

        controller.handleInput(keyStroke);

        assertTrue(controller.shouldStartGame());
        assertFalse(controller.shouldQuitGame());
    }

    @Test
    @DisplayName("HandleInput: Quit Game on 'q' Key")
    void handleInput_QuitGame() {

        when(keyStroke.getKeyType()).thenReturn(KeyType.Character);
        when(keyStroke.getCharacter()).thenReturn('q');

        controller.handleInput(keyStroke);

        assertTrue(controller.shouldQuitGame());
        assertFalse(controller.shouldStartGame());
    }

    @Test
    @DisplayName("HandleInput: Invalid Key Character")
    void handleInput_InvalidKey() {
        // Arrange
        when(keyStroke.getKeyType()).thenReturn(KeyType.Character);
        when(keyStroke.getCharacter()).thenReturn('x'); // Invalid character

        // Act
        controller.handleInput(keyStroke);

        // Assert
        assertFalse(controller.shouldStartGame());
        assertFalse(controller.shouldQuitGame());
    }

    @Test
    @DisplayName("HandleInput: Null KeyStroke")
    void handleInput_NullKey() {
        controller.handleInput(null);

        assertFalse(controller.shouldStartGame());
        assertFalse(controller.shouldQuitGame());
    }

    @Test
    @DisplayName("HandleInput: Non-Character Key Type")
    void handleInput_NonCharacterKeyType() {
        when(keyStroke.getKeyType()).thenReturn(KeyType.ArrowLeft);

        controller.handleInput(keyStroke);

        assertFalse(controller.shouldStartGame());
        assertFalse(controller.shouldQuitGame());
    }

    @Test
    @DisplayName("Initial State: No Key Pressed")
    void initialState_NoKeyPressed() {
        // Assert initial state
        assertFalse(controller.shouldStartGame());
        assertFalse(controller.shouldQuitGame());
    }
}
