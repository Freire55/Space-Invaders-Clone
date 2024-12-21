package org.example.model;

import org.example.utils.Position;

public class Bullet {
    private Position position;

    public Bullet(int startX, int startY) {
        this.position = new Position(startX, startY);
    }

    public void moveUp() {
        position.setY(position.getY() - 1);
    }

    public void moveDown() {
        position.setY(position.getY() + 1);
    }

    // Getters and Setters
    public Position getPosition() {
        return position;
    }

    public void setPosition(Position position) {
        this.position = position;
    }
}