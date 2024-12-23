package org.example.states;

import org.example.model.Arena;
import org.example.controller.GameController;
import org.example.viewer.game.GameViewer;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.graphics.TextGraphics;

public class PlayingState implements GameState {
    private final Arena arena;
    private final GameController controller;
    private final GameViewer viewer;

    public PlayingState(Arena arena) {
        this.arena = arena;
        this.controller = new GameController(arena);
        this.viewer = new GameViewer(arena);
    }

    @Override
    public void handleInput(KeyStroke key) {
        controller.handleInput(key);
    }

    @Override
    public void update() {
        arena.update();
        if (arena.isGameOver()) {
            arena.setGameOver(true);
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