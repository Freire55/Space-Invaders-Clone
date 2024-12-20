package org.example;

import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.TextColor;

public class MovingObstacle {
    private Position position;
    private boolean movingRight;
    private int speed;

    public MovingObstacle(Position position, boolean movingRight, int speed) {
        this.position = position;
        this.movingRight = movingRight;
        this.speed = speed;
    }

    public Position getPosition() {
        return position;
    }

    public void setPosition(Position position) {
        this.position = position;
    }

    public void draw(TextGraphics graphics) {
        graphics.setForegroundColor(TextColor.Factory.fromString("#FF5733")); // Orange color
        graphics.putString(position.getX(), position.getY(), "O");
    }

    public void update(int arenaWidth) {
        if (movingRight) {
            position.setX(position.getX() + speed);
            if (position.getX() >= arenaWidth - 1) {
                movingRight = false;
            }
        } else {
            position.setX(position.getX() - speed);
            if (position.getX() <= 0) {
                movingRight = true;
            }
        }
    }

    public boolean collidesWith(Position otherPosition) {
        return position.getX() == otherPosition.getX() && position.getY() == otherPosition.getY();
    }
}