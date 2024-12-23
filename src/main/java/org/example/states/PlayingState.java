package org.example.states;

import org.example.model.Arena;
import org.example.controller.GameController;
import org.example.viewer.game.ArenaViewer;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.graphics.TextGraphics;

public class PlayingState implements GameState {
    private final Arena arena;
    private final GameController controller;
    private final ArenaViewer viewer;

    public PlayingState(Arena arena) {
        this.arena = arena;
        this.controller = new GameController(arena);
        this.viewer = new ArenaViewer(arena);
    }

    @Override
    public void handleInput(KeyStroke key) {
        controller.handleInput(key); // Delegate input to GameController
    }

    @Override
    public void update() {
        arena.update(); // Update arena state
        if (arena.isGameOver()) {
            arena.setGameOver(true); // Reset arena state
        }
    }

    @Override
    public void render(TextGraphics graphics) {
        viewer.draw(graphics); // Render arena view
    }

    public boolean shouldExitGame() {
        return controller.shouldExitGame();
    }
}