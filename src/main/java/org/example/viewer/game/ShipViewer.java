package org.example.viewer.game;

import org.example.model.Ship;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.TerminalPosition;

public class ShipViewer {
    public void draw(Ship ship, TextGraphics graphics) {
        graphics.setForegroundColor(TextColor.Factory.fromString("#00FFFF"));
        String[] representation = {
                "  ▀█▀ ▀ ▀█▀  ",
                " ▄█▄█▄█▄█▄█▄ ",
                "  ▄███████▄  ",
                "   ▄▄███▄▄   "
        };

        for (int i = 0; i < representation.length; i++) {
            graphics.putString(
                    new TerminalPosition(ship.getPosition().getX() - 6, ship.getPosition().getY() - i),
                    representation[i]
            );
        }
    }
}
