package org.example.viewer;

import org.example.model.Bullet;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.TerminalPosition;

public class BulletViewer {
    public void draw(Bullet bullet, TextGraphics graphics) {
        graphics.setForegroundColor(TextColor.Factory.fromString("#FF0000")); // Red for bullets
        graphics.putString(
                new TerminalPosition(bullet.getPosition().getX(), bullet.getPosition().getY()),
                "|"
        );
    }
}
