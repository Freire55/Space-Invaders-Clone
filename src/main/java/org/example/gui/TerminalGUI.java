package org.example.gui;

import com.googlecode.lanterna.screen.Screen;
import com.googlecode.lanterna.input.KeyStroke;

import java.io.IOException;

public class TerminalGUI extends GUI {
    public TerminalGUI(int width, int height) throws IOException {
        super(width, height);
    }

    // Constructor for testing
    public TerminalGUI(Screen screen) {
        super(screen);
    }

    public void refresh() throws IOException {
        getScreen().refresh();
    }

    public void clear() throws IOException {
        getScreen().clear();
    }

    public KeyStroke pollInput() throws IOException {
        return getScreen().pollInput();
    }
}
