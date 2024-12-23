package org.example.viewer.game;

import org.example.model.Bullet;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.TerminalPosition;

public class BulletViewer {
    public void draw(Bullet bullet, TextGraphics graphics) {
        if (bullet.getType() == Bullet.BulletType.SHIP) {
            graphics.setForegroundColor(TextColor.Factory.fromString("#00FF00")); // Green for ship bullets
        } else if (bullet.getType() == Bullet.BulletType.MONSTER) {
            graphics.setForegroundColor(TextColor.Factory.fromString("#FF0000")); // Red for monster bullets
        }

        graphics.putString(
                new TerminalPosition(bullet.getPosition().getX(), bullet.getPosition().getY()),
                "|"
        );
    }
}
