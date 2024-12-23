package org.example.controller;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;

public class MenuController {
    private boolean startGame = false;
    private boolean quitGame = false;

    public void handleInput(KeyStroke key) {
        if (key == null) return;

        if (key.getKeyType() == KeyType.Character) {
            if (key.getCharacter() == '1') {
                startGame = true;
            } else if (key.getCharacter() == 'q') {
                quitGame = true;
            }
        }
    }

    public boolean shouldStartGame() {
        return startGame;
    }

    public boolean shouldQuitGame() {
        return quitGame;
    }
}
