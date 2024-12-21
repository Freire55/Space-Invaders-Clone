package org.example.viewer;

import org.example.model.MovingObstacle;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.TerminalPosition;

public class MovingObstacleViewer {
    public void draw(MovingObstacle obstacle, TextGraphics graphics) {
        graphics.setForegroundColor(TextColor.Factory.fromString("#808080"));
        graphics.putString(new TerminalPosition(obstacle.getPosition().getX(), obstacle.getPosition().getY()), "O");
    }
}