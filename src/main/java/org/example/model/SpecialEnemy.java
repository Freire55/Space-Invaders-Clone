package org.example.model;

import org.example.utils.Position;

import java.util.List;
import java.util.Random;

public class SpecialEnemy implements Enemy, RemovableObject<Enemy> {

    private Position position;
    private boolean active;
    private boolean movingRight;
    private int points;
    private int updateCounter = 0;
    private final int SPEED = 2;
    private int monsterSCounter = 0;
    private int monsterSAppearInterval;
    private static final int MIN_MONSTER_S_INTERVAL = 100;
    private static final int MAX_MONSTER_S_INTERVAL = 300;

    public SpecialEnemy() {
        Random random = new Random();
        int[] pointsOptions = {50, 100, 150, 200, 250};

        this.active = false;
        this.position = new Position(-5, 5);
        this.movingRight = true;
        this.points = pointsOptions[random.nextInt(pointsOptions.length)];

        monsterSAppearInterval = MIN_MONSTER_S_INTERVAL + (int)(Math.random() * (MAX_MONSTER_S_INTERVAL - MIN_MONSTER_S_INTERVAL));
    }

    public void activate(int startX, boolean movingRight) {
        this.active = true;
        this.position = new Position(startX, 5);
        this.movingRight = movingRight;
    }

    public boolean isActive() {
        return active;
    }


    public Position getPosition() {
        return position;
    }


    public void setPosition(Position position) {
        this.position = position;
    }

    @Override
    public boolean hit(Bullet bullet) {
        Position bulletPos = bullet.getPosition();
        Position monsterPos = this.getPosition();

        if (bulletPos.getX() == monsterPos.getX() && bulletPos.getY() == monsterPos.getY()) {
            active = false;
            return true;
        }

        if (bullet.getPreviousPosition() != null) {
            int startY = Math.min(bullet.getPreviousPosition().getY(), bulletPos.getY());
            int endY = Math.max(bullet.getPreviousPosition().getY(), bulletPos.getY());

            if (bulletPos.getX() == monsterPos.getX() && monsterPos.getY() >= startY && monsterPos.getY() <= endY) {
                active = false;
                return true;
            }
        }

        return false;
    }

    @Override
    public int getPoints() {
        return points;
    }

    // Update position based on movement
    @Override
    public void update(int ArenaWidth) {
        if (!active && ++monsterSCounter >= monsterSAppearInterval) {
            boolean startFromLeft = Math.random() < 0.5; // Randomly choose side
            int startX = startFromLeft ? 0 : ArenaWidth - 1;
            this.activate(startX, startFromLeft);

            monsterSCounter = 0;
            monsterSAppearInterval = MIN_MONSTER_S_INTERVAL +
                    (int)(Math.random() * (MAX_MONSTER_S_INTERVAL - MIN_MONSTER_S_INTERVAL));
        }

        if (!active) return;

        updateCounter++;
        if (updateCounter >= SPEED) {
            if (movingRight) {
                position.setX(position.getX() + 1);
                if (position.getX() >= 140) {
                    active = false;
                }
            } else {
                position.setX(position.getX() - 1);
                if (position.getX() <= 0) {
                    active = false;
                }
            }
            updateCounter = 0;
        }
    }

    @Override
    public void remove(List<Enemy> enemies){}
}
