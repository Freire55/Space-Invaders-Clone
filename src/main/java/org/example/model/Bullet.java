package org.example.model;

import org.example.utils.Position;

import java.util.List;

public class Bullet extends ArenaElement implements Entity, RemovableObject<Bullet>{
    public enum BulletType {
        SHIP,
        MONSTER
    }

    private Position previousPosition;
    private BulletType type;

    public Bullet(Position position, BulletType type) {
        super(position);
        this.type = type;
    }

    public void moveUp() {
        previousPosition = new Position(this.getPosition().getX(), this.getPosition().getY());
        this.setPosition(new Position(this.getPosition().getX(), this.getPosition().getY() - 1));
    }

    public void moveDown() {
        previousPosition = new Position(this.getPosition().getX(), this.getPosition().getY());
        this.setPosition(new Position(this.getPosition().getX(), this.getPosition().getY() + 1));
    }

    @Override
    public boolean hit(Bullet bullet) {
        int bulletX = bullet.getPosition().getX();
        int bulletY = bullet.getPosition().getY();
        return (this.getPosition().getX() == bulletX && this.getPosition().getY() == bulletY+1);
    }

    @Override
    public void remove(List<Bullet> bullets){
        bullets.remove(this);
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