package org.example.viewer.game;

import org.example.model.Block;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.TerminalPosition;

public class BlockViewer {
    public void draw(Block block, TextGraphics graphics) {
        graphics.setForegroundColor(TextColor.Factory.fromString("#00FF00")); // Green color for blocks

        String[] lines = block.getLines();
        int startX = block.getPosition().getX();
        int startY = block.getPosition().getY();

        for (int i = 0; i < lines.length; i++) {
            graphics.putString(new TerminalPosition(startX, startY + i), lines[i]);
        }
    }
}
