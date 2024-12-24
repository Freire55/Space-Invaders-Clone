package org.example.viewer.game;

import org.example.model.Asteroid;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.TerminalPosition;
import org.example.viewer.Viewer;

public class AsteroidViewer{
    public void draw(Asteroid obstacle, TextGraphics graphics) {
        graphics.setForegroundColor(TextColor.Factory.fromString("#808080")); //Red
        graphics.putString(new TerminalPosition(obstacle.getPosition().getX(), obstacle.getPosition().getY()), "O");
    }
}