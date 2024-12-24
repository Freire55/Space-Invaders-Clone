package org.example.controller;

import org.example.states.GameState;
import org.example.states.PlayingState;
import org.example.states.GameOverState;
import org.example.states.MenuState;
import org.example.model.Arena;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.graphics.TextGraphics;

import java.io.IOException;

public class StateController {
    private GameState currentState;
    private final Arena arena;

    public StateController(GameState initialState, Arena arena) {
        this.currentState = initialState;
        this.arena = arena;
    }

    public void setState(GameState newState) {
        this.currentState = newState;
    }

    public void handleInput(KeyStroke key) {
        currentState.handleInput(key);

        if (currentState instanceof MenuState menuState) {
            if (menuState.shouldStartGame()) {
                currentState = new PlayingState(arena);
            }
            if (menuState.shouldQuitGame()) {
                System.exit(0); // Explicit quit if needed
            }
        }

        if (arena.isGameOver() && !(currentState instanceof GameOverState)) {
            currentState = new GameOverState(arena);
        }
    }

    public void update() {
        currentState.update();

        if (arena.isGameOver() && !(currentState instanceof GameOverState)) {
            currentState = new GameOverState(arena);
        }

        if (currentState instanceof GameOverState gameOverState && gameOverState.shouldTransitionToPlaying()) {
            currentState = new PlayingState(arena);
        }
    }

    public void render(TextGraphics graphics) throws IOException {
        currentState.render(graphics);
    }

    public boolean shouldExitGame() {
        if (currentState instanceof PlayingState playingState) {
            return playingState.shouldExitGame();
        }
        if (currentState instanceof MenuState menuState) {
            return menuState.shouldQuitGame();
        }
        return false;
    }
}
