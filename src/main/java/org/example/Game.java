package org.example;

import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.googlecode.lanterna.screen.Screen;
import com.googlecode.lanterna.screen.TerminalScreen;
import com.googlecode.lanterna.terminal.DefaultTerminalFactory;
import com.googlecode.lanterna.terminal.Terminal;

import java.io.IOException;

public class Game {

    Screen screen;
    Arena arena;
    private TerminalSize lastTerminalSize;
    private long lastBulletMoveTime = 0;
    private static final long BULLET_MOVE_INTERVAL = 100_000_000L;
    private long lastShootTime = 0;
    private static final long SHOOT_COOLDOWN = 500_000_000L;

    public Game() throws IOException {
        arena = new Arena(140, 60);

        TerminalSize terminalSize = new TerminalSize(arena.getCols(), arena.getRows());
        DefaultTerminalFactory terminalFactory = new DefaultTerminalFactory()
                .setInitialTerminalSize(terminalSize);

        Terminal terminal = terminalFactory.createTerminal();
        screen = new TerminalScreen(terminal);

        screen.setCursorPosition(null);
        screen.startScreen();
        screen.doResizeIfNecessary();

        lastTerminalSize = screen.getTerminalSize();
    }


    private void draw() throws IOException {
        screen.clear();
        arena.draw(screen.newTextGraphics());
        screen.refresh();
    }

    public void processInput(KeyStroke key) {
        if (arena.isGameOver()) {
            arena.restartGame(key);
            return;
        }

        if (key.getKeyType() == KeyType.ArrowLeft) {
            arena.moveShipLeft();
        } else if (key.getKeyType() == KeyType.ArrowRight) {
            arena.moveShipRight();
        } else if (key.getKeyType() == KeyType.Character && key.getCharacter() == ' ') {
            long currentTime = System.nanoTime();
            if (currentTime - lastShootTime >= SHOOT_COOLDOWN) {
                arena.shootBullet();
                lastShootTime = currentTime;
            }
        }
    }

    public void run() throws IOException {
        while (true) {
            long currentTime = System.nanoTime();
            long deltaTime = currentTime - lastBulletMoveTime;

            if (!arena.isGameOver()) {
                if (deltaTime >= BULLET_MOVE_INTERVAL) {
                    arena.update();
                    arena.updateMonsters();
                    arena.monstersShootRandomly();
                    lastBulletMoveTime = currentTime;
                }
            }

            screen.doResizeIfNecessary();
            draw();

            KeyStroke key = screen.pollInput();
            if (key != null) {
                if (key.getKeyType() == KeyType.Character && key.getCharacter() == 'q') {
                    screen.stopScreen();
                    break;
                }
                if (key.getKeyType() == KeyType.EOF) {
                    break;
                }
                processInput(key);
                if (arena.isGameOver()) {
                    arena.restartGame(key);
                }
                else {
                    processInput(key);
                }
            }
        }
    }
}
