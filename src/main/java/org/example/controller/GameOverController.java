package org.example.controller;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import org.example.model.Arena;

public class GameOverController {
    private final Arena arena;
    private boolean restartGame = false;

    public GameOverController(Arena arena) {
        this.arena = arena;
    }

    public void handleInput(KeyStroke key) {
        if (key == null) return;

        switch (key.getKeyType()) {
            case Character -> {
                if (key.getCharacter() == ' ') {
                    restartGame = true;
                } else if (key.getCharacter() == 'q') {
                    System.exit(0);
                }
            }
        }
    }

    public boolean shouldRestartGame() {
        return restartGame;
    }
}
