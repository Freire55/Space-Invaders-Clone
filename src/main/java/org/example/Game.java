package org.example;

import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.TextCharacter;
import com.googlecode.lanterna.input.KeyType;
import com.googlecode.lanterna.screen.Screen;
import com.googlecode.lanterna.screen.TerminalScreen;
import com.googlecode.lanterna.terminal.DefaultTerminalFactory;
import com.googlecode.lanterna.terminal.Terminal;
import com.googlecode.lanterna.input.KeyStroke;


import java.io.IOException;

public class Game {

    Screen screen;

    Arena arena ;

    Ship ship;

    private long lastBulletMoveTime = 0;

    private static final long BULLET_MOVE_INTERVAL = 500_000_000L;

    public Game() throws IOException {
        arena = new Arena(40, 20);
        ship = new Ship(arena.getCols() / 2, arena.getRows() - 2, 3);

        TerminalSize terminalSize = new TerminalSize(arena.getCols(), arena.getRows());
        DefaultTerminalFactory terminalFactory = new DefaultTerminalFactory()
                .setInitialTerminalSize(terminalSize);

        Terminal terminal = terminalFactory.createTerminal();
        screen = new TerminalScreen(terminal);

        screen.setCursorPosition(null);
        screen.startScreen();
        screen.doResizeIfNecessary();

    }

    private void draw() throws IOException {
        arena.draw(screen.newTextGraphics());

        ship.draw(screen.newTextGraphics());
        ship.drawBullets(screen.newTextGraphics());
        screen.refresh();

    }

    private void processInput(KeyStroke key) {


        if (key.getKeyType() == KeyType.ArrowLeft) {
            ship.moveLeft();
        } else if (key.getKeyType() == KeyType.ArrowRight) {
            ship.moveRight(arena.getCols());
        } else if (key.getKeyType() == KeyType.Character && key.getCharacter() == ' ') {
            ship.shoot();
        }
    }

    public void run() throws IOException {
        long currentTime = System.nanoTime();
        while (true){
            if (currentTime - lastBulletMoveTime >= BULLET_MOVE_INTERVAL) {
                ship.updateBullets();
                lastBulletMoveTime = currentTime;
            }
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
            }
            currentTime = System.nanoTime();
        }
    }


}