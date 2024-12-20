package org.example;

import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;

import java.util.Random;

public class SpecialEnemy implements Enemy{

    private Position position;
    private boolean active;
    private boolean movingRight;
    private int points;
    private int updateCounter = 0;
    private final int SPEED = 2;

    public SpecialEnemy() {
        Random random = new Random();
        int[] pointsOptions = {50, 100, 150, 200, 250};

        this.active = false;
        this.position = new Position(-5, 5);
        this.movingRight = true;
        this.points = pointsOptions[random.nextInt(pointsOptions.length)];
    }

    public void activate(int startX, boolean movingRight) {
        this.active = true;
    }

    public boolean isActive() {
        return active;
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
    public void draw(TextGraphics graphics) {
        graphics.setForegroundColor(TextColor.Factory.fromString("#FFD700"));
        graphics.putString(position.getX(), position.getY(), "S");
    }

    public boolean hit(int bulletX, int bulletY){
        if ((position.getX() <= bulletX && bulletX <= position.getX() + 1) && (position.getY() <= bulletY && bulletY <= position.getY() + 1)){
            setPosition(new Position(-5, 5));
            return true;
        };
        return false;

    }

    @Override
    public int getPoints() {
        return points;
    }

    public void update() {
        updateCounter++;
        if (active) {
            if (updateCounter >= SPEED) {
                if (movingRight) {
                    position.setX(position.getX() + 1);
                    if (position.getX() >= 140) {
                        active = false;
                        movingRight = false;
                    }
                } else {
                    position.setX(position.getX() - 1);
                    if (position.getX() <= -5) {
                        active = false;
                        movingRight = true;
                    }
                }
                updateCounter = 0;
            }
        }
    }
}
