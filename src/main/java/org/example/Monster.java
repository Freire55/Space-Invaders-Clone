package org.example;

import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.screen.Screen;

public abstract class Monster implements Enemy {
    protected Position position;
    protected boolean movingRight = true;
    private static int stepsSinceLastDescend = 0;

    public Monster(Position position){
        this.position = position;
    }

    @Override
    public abstract void draw(TextGraphics graphics);

    @Override
    public void setPosition(Position position) {
        this.position = position;
    }

    @Override
    public Position getPosition (){
        return position;
    }

    public Bullet shoot() {
        return new Bullet(position.getX(), position.getY() + 1);
    }


}
