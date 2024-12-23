package org.example.model;

import org.example.utils.Position;

public abstract class Monster extends ArenaElement implements Enemy {
    private final int points;

    public Monster(Position position, int points) {
        super(position);
        this.points = points;
    }

    public void move(int deltaX, int deltaY) {
        this.getPosition().setX(this.getPosition().getX() + deltaX);
        this.getPosition().setY(this.getPosition().getY() + deltaY);
    }


    @Override
    public int getPoints() {
        return points;
    }

    @Override
    public void update(int cols){}

    public Bullet shoot() {
        return new Bullet(new Position(this.getPosition().getX(), this.getPosition().getY() + 1), Bullet.BulletType.MONSTER);
    }

    @Override
    public boolean hit(int bulletX, int bulletY) {
        return (this.getPosition().getX() == bulletX && this.getPosition().getY() == bulletY+1);
    }
}