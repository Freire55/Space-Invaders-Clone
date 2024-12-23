package org.example.states;

import org.example.controller.MenuController;
import org.example.viewer.menu.MenuViewer;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.graphics.TextGraphics;

import java.io.IOException;

public class MenuState implements GameState {
    private final MenuController controller;
    private final MenuViewer viewer;

    private boolean startGame = false;
    private boolean quitGame = false;

    public MenuState(int cols, int rows) {
        this.controller = new MenuController();
        this.viewer = new MenuViewer(cols, rows);
    }

    @Override
    public void handleInput(KeyStroke key) {
        controller.handleInput(key);
        startGame = controller.shouldStartGame();
        quitGame = controller.shouldQuitGame();
    }

    @Override
    public void update() {
    }

    @Override
    public void render(TextGraphics graphics) throws IOException {
        viewer.draw(graphics);
    }

    public boolean shouldStartGame() {
        return startGame;
    }

    public boolean shouldQuitGame() {
        return quitGame;
    }
}