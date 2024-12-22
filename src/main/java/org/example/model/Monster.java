package org.example.model;

import org.example.utils.Position;

public abstract class Monster implements Enemy {
    protected Position position;
    private final int points;

    public Monster(Position position, int points) {
        this.position = position;
        this.points = points;
    }

    public void move(int deltaX, int deltaY) {
        position.setX(position.getX() + deltaX);
        position.setY(position.getY() + deltaY);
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
    public int getPoints() {
        return points;
    }

    public Bullet shoot() {
        return new Bullet(position.getX(), position.getY() + 1, Bullet.BulletType.MONSTER);
    }

    public boolean hit(int bulletX, int bulletY) {
        return (position.getX() == bulletX && position.getY() == bulletY+1);
    }
}