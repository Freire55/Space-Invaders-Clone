package org.example.model;

import org.example.utils.Position;

import java.util.ArrayList;
import java.util.List;

public class Ship {
    private Position position;
    private int lives;
    private List<Bullet> bullets;
    private final boolean[][] shipHitbox = {
            {false, false, false, true, true, true, true, true, true, true, false, false, false},
            {false, false, true, true, true, true, true, true, true, true, true, false, false},
            {false, true, true, true, true, true, true, true, true, true, true, true, false},
            {false, false, true, false, true, false, false, true, false, false, true, false, false}
    };

    public Ship(int startX, int startY, int lives) {
        this.position = new Position(startX, startY);
        this.lives = lives;
        this.bullets = new ArrayList<>();
    }

    public void moveLeft() {
        if (position.getX() > 0) {
            position.setX(position.getX() - 1);
        }
    }

    public void moveRight(int screenWidth) {
        if (position.getX() < screenWidth - 1) {
            position.setX(position.getX() + 1);
        }
    }

    public void shoot() {
         bullets.add(new Bullet(position.getX(), position.getY() - 4, Bullet.BulletType.SHIP));
    }

    public void updateBullets() {
        bullets.forEach(bullet -> {
            if (bullet.getType() == Bullet.BulletType.SHIP) {
                bullet.moveUp(); // Ship bullets move up
            } else if (bullet.getType() == Bullet.BulletType.MONSTER) {
                bullet.moveDown(); // Monster bullets move down
            }
        });

        // Remove bullets that are out of bounds
        bullets.removeIf(b -> b.getPosition().getY() < 0 || b.getPosition().getY() >= 60);
    }

    public boolean hit(int bulletX, int bulletY) {
        int shipWidth = 13;
        int shipHeight = 4;
        int localX = bulletX - (position.getX() - 6);
        int localY = position.getY() - bulletY;
        if (localX >= 0 && localX < shipWidth && localY >= 0 && localY < shipHeight) {
            return shipHitbox[localY][localX];
        }
        return false;
    }

    public void takeDamage() {
        lives--;
    }

    public boolean isAlive() {
        return lives > 0;
    }

    public int getLives() {
        return lives;
    }

    public void setLives(int lives) {
        this.lives = lives;
    }

    public Position getPosition() {
        return position;
    }

    public List<Bullet> getBullets() {
        return bullets;
    }
}