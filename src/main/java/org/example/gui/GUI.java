package org.example.gui;

import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.screen.Screen;
import com.googlecode.lanterna.terminal.Terminal;
import com.googlecode.lanterna.terminal.DefaultTerminalFactory;

import java.io.IOException;

public class GUI {
    private Screen screen;
    private Terminal terminal;

    // Default constructor
    public GUI(int width, int height) throws IOException {
        TerminalSize terminalsize = new TerminalSize(width, height);
        Terminal terminal = new DefaultTerminalFactory()
                .setInitialTerminalSize(terminalsize)
                .createTerminal();
        this.screen = new com.googlecode.lanterna.screen.TerminalScreen(terminal);
        this.screen.setCursorPosition(null);
        this.screen.startScreen();
    }

    // Dependency Injection constructor (for testing)
    public GUI(Screen screen) {
        this.screen = screen;
    }

    public Screen getScreen() {
        return screen;
    }

    public void close() throws IOException {
        if (screen != null) {
            screen.stopScreen();
        }
    }
}
