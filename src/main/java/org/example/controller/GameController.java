package org.example.controller;

import org.example.model.Arena;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;



public class GameController {
    private final Arena arena;
    private long lastShootTime = 0;
    private static final long SHOOT_COOLDOWN = 500_000_000L;
    private boolean exitGame = false;

    public GameController(Arena arena) {
        this.arena = arena;
    }

    public void handleInput(KeyStroke key) {
        if (key == null) return;
        switch (key.getKeyType()) {
            case ArrowLeft -> arena.moveShipLeft();
            case ArrowRight -> arena.moveShipRight();
            case Character -> {
                if (key.getCharacter() == ' ') {
                    long currentTime = System.nanoTime();
                    if (currentTime - lastShootTime >= SHOOT_COOLDOWN) {
                        arena.shootBullet();
                        lastShootTime = currentTime;
                    }
                } else if (key.getCharacter() == 'q') {
                    exitGame = true;
                }
            }
            default -> {
                // Ignore other inputs
            }
        }
    }

    public boolean shouldExitGame() {
        return exitGame;
    }

    public void update() {
        arena.update();
        arena.updateMonsters();
        arena.monstersShootRandomly();
    }
}