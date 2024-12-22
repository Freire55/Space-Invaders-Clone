package org.example.model;

import org.example.utils.Position;

public class Asteroid implements MovingObstacle{
    private Position position;
    private boolean movingRight;
    private int speed;

    public Asteroid(Position position, boolean movingRight, int speed) {
        this.position = position;
        this.movingRight = movingRight;
        this.speed = speed;
    }

    @Override
    public Position getPosition() {
        return position;
    }

    @Override
    public void setPosition(Position position) {
        this.position = position;
    }

    @Override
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

    @Override
    public boolean hit(int bulletX, int bulletY) {
        return (position.getX() == bulletX && position.getY() == bulletY+1);
    }
}