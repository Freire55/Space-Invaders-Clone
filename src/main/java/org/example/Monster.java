package org.example;

import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.screen.Screen;

public abstract class Monster {
    public Position position;

    public Monster(Position position){
        this.position = position;
    }

    public abstract void draw(TextGraphics graphics);

    public void setPosition(Position position) {
        this.position = position;
    }

    public Position getPosition (){
        return position;
    }

    public Bullet shoot() {
        return new Bullet(position.getX(), position.getY() + 1);  // Bullet starts below the monster
    }
}
