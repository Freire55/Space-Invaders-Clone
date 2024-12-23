package org.example.states;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.graphics.TextGraphics;
import org.example.controller.GameOverController;
import org.example.viewer.gameover.GameOverViewer;
import org.example.model.Arena;

import java.io.IOException;

public class GameOverState implements GameState {
    private final Arena arena;
    private final GameOverController controller;
    private final GameOverViewer viewer;
    private boolean restartGame = false;

    public GameOverState(Arena arena) {
        this.arena = arena; // Store the arena instance
        this.controller = new GameOverController(arena);
        this.viewer = new GameOverViewer();
    }

    @Override
    public void handleInput(KeyStroke key) {
        controller.handleInput(key);
        if (controller.shouldRestartGame()) {
            arena.restartGame();
            restartGame = true;
        }
    }

    @Override
    public void update() {
    }

    @Override
    public void render(TextGraphics graphics) throws IOException {
        viewer.draw(graphics, arena.getCols(), arena.getRows());
    }

    public boolean shouldTransitionToPlaying() {
        return restartGame;
    }
}
