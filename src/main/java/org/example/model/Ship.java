package org.example.model;

import org.example.utils.Position;

import java.util.ArrayList;
import java.util.List;

public class Ship extends ArenaElement implements Entity{
    private int lives;
    private List<Bullet> bullets;
    private final boolean[][] shipHitbox = {
            {false, false, false, true, true, true, true, true, true, true, false, false, false},
            {false, false, true, true, true, true, true, true, true, true, true, false, false},
            {false, true, true, true, true, true, true, true, true, true, true, true, false},
            {false, false, true, false, true, false, false, true, false, false, true, false, false}
    };

    public Ship(Position position, int lives) {
        super(position);
        this.lives = lives;
        this.bullets = new ArrayList<>();
    }

    public void moveLeft() {
        if (this.getPosition().getX() > 0) {
            this.getPosition().setX(this.getPosition().getX() - 1);
        }
    }

    public void moveRight(int screenWidth) {
        if (this.getPosition().getX() < screenWidth - 1) {
            this.getPosition().setX(this.getPosition().getX() + 1);
        }
    }

    public void shoot() {
         bullets.add(new Bullet(new Position(this.getPosition().getX(), this.getPosition().getY() - 4), Bullet.BulletType.SHIP));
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

    @Override
    public boolean hit(Bullet bullet) {
        int bulletX = bullet.getPosition().getX();
        int bulletY = bullet.getPosition().getY();

        int shipWidth = 13;
        int shipHeight = 4;
        int localX = bulletX - (this.getPosition().getX() - 6);
        int localY = this.getPosition().getY() - bulletY;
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


    public List<Bullet> getBullets() {
        return bullets;
    }
}