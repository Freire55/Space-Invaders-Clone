package org.example.states;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.graphics.TextGraphics;
import java.io.IOException;

public interface GameState {
    void handleInput(KeyStroke key);
    void update();
    void render(TextGraphics graphics) throws IOException;
}