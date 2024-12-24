package org.example.viewer.menu;

import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.TerminalPosition;
import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.graphics.TextGraphics;
import org.example.viewer.Viewer;

public class MenuViewer implements Viewer {
    private final int cols;
    private final int rows;

    public MenuViewer(int cols, int rows) {
        this.cols = Math.max(cols, 0);
        this.rows = Math.max(rows, 0);
    }

    @Override
    public void draw(TextGraphics graphics) {
        if (graphics == null) {
            throw new NullPointerException("TextGraphics cannot be null");
        }

        graphics.setBackgroundColor(TextColor.Factory.fromString("#000000"));
        graphics.fillRectangle(new TerminalPosition(0, 0), new TerminalSize(cols, rows), ' ');

        if (cols > 0 && rows > 0) {
            graphics.setForegroundColor(TextColor.Factory.fromString("#FFFFFF"));
            graphics.putString(cols / 2 - 5, rows / 2 - 2, "MAIN MENU");
            graphics.putString(cols / 2 - 10, rows / 2, "1 - Start Game");
            graphics.putString(cols / 2 - 10, rows / 2 + 1, "Q - Quit Game");
        }
    }
}
