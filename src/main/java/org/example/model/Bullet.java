package org.example.model;

import org.example.utils.Position;

public class Bullet {
    public enum BulletType {
        SHIP,
        MONSTER
    }

    private Position previousPosition;
    private Position position;
    private BulletType type;

    public Bullet(int startX, int startY, BulletType type) {
        this.position = new Position(startX, startY);
        this.type = type;
    }

    public void moveUp() {
        previousPosition = new Position(position.getX(), position.getY());
        position.setY(position.getY() - 1);
    }

    public void moveDown() {
        previousPosition = new Position(position.getX(), position.getY());
        position.setY(position.getY() + 1);
    }

    // Getters and Setters
    public Position getPosition() {
        return position;
    }

    public void setPosition(Position position) {
        this.position = position;
    }
    public BulletType getType() {
        return type;
    }
    public void setType(BulletType type) {
        this.type = type;
    }
    public Position getPreviousPosition() {
        return previousPosition;
    }
}