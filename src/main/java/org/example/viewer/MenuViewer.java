package org.example.viewer;

import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.TerminalPosition;
import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.graphics.TextGraphics;

public class MenuViewer {
    private final int cols;
    private final int rows;

    public MenuViewer(int cols, int rows) {
        this.cols = cols;
        this.rows = rows;
    }

    public void draw(TextGraphics graphics) {
        graphics.setBackgroundColor(TextColor.Factory.fromString("#000000"));
        graphics.fillRectangle(new TerminalPosition(0, 0), new TerminalSize(cols, rows), ' ');

        graphics.setForegroundColor(TextColor.Factory.fromString("#FFFFFF"));
        graphics.putString(cols / 2 - 5, rows / 2 - 2, "MAIN MENU");
        graphics.putString(cols / 2 - 10, rows / 2, "1 - Start Game");
        graphics.putString(cols / 2 - 10, rows / 2 + 1, "Q - Quit Game");
    }
}
