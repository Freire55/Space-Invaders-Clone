package org.example.model;

import org.example.utils.Position;

import java.util.List;

public class Asteroid extends ArenaElement implements MovingObstacle {
    private boolean movingRight;
    private int speed;

    public Asteroid(Position position, boolean movingRight, int speed) {
        super(position);
        this.movingRight = movingRight;
        this.speed = speed;
    }


    @Override
    public void update(int arenaWidth) {
        if (movingRight) {
            this.getPosition().setX(this.getPosition().getX() + speed);
            if (this.getPosition().getX() >= arenaWidth - 1) {
                movingRight = false;
            }
        } else {
            this.getPosition().setX(this.getPosition().getX() - speed);
            if (this.getPosition().getX() <= 0) {
                movingRight = true;
            }
        }
    }

    @Override
    public boolean hit(Bullet bullet) {
        Position bulletPos = bullet.getPosition();
        Position monsterPos = this.getPosition();

        if (bulletPos.getX() == monsterPos.getX() && bulletPos.getY() == monsterPos.getY()) {
            return true;
        }

        if (bullet.getPreviousPosition() != null) {
            int startY = Math.min(bullet.getPreviousPosition().getY(), bulletPos.getY());
            int endY = Math.max(bullet.getPreviousPosition().getY(), bulletPos.getY());

            if (bulletPos.getX() == monsterPos.getX() && monsterPos.getY() >= startY && monsterPos.getY() <= endY) {
                return true;
            }
        }

        return false;
    }

}