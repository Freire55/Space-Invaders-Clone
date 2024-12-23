package org.example.viewer.game;

import org.example.model.SpecialEnemy;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.TerminalPosition;

public class SpecialEnemyViewer {
    public void draw(SpecialEnemy enemy, TextGraphics graphics) {
        if (!enemy.isActive()) return;

        graphics.setForegroundColor(TextColor.Factory.fromString("#FFD700"));
        graphics.putString(
                new TerminalPosition(enemy.getPosition().getX(), enemy.getPosition().getY()),
                "S"
        );
    }
}
