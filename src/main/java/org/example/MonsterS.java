package org.example;

import com.googlecode.lanterna.TextCharacter;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.screen.Screen;

public class MonsterS implements Enemy{

    private Position position;
    private boolean active;
    private boolean movingRight;

    public MonsterS() {
        this.active = false;
        this.position = new Position(-5, 5);
        this.movingRight = true;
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

    public void update() {
        if (active) {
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
        }
    }
}
