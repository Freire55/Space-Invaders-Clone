package org.example;

import com.googlecode.lanterna.TextCharacter;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.screen.Screen;

public class MonsterS implements Enemy{

    private Position position;
    private boolean movingRight = true;

    public MonsterS(Position position) {
        this.position = position;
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
        graphics.setForegroundColor(TextColor.Factory.fromString("#FFD700")); // Golden color
        graphics.putString(position.getX(), position.getY(), "S");
    }

    public void update() {
        if (movingRight) {
            position.setX(position.getX() + 1);
            if (position.getX() >= 120) movingRight = false; // Reverse at edge
        } else {
            position.setX(position.getX() - 1);
            if (position.getX() <= 0) movingRight = true; // Reverse at edge
        }
    }
}
