package org.example;

import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.screen.Screen;

public abstract class Monster implements Enemy {
    protected Position position;
    private int points;

    public Monster(Position position, int points) {
        this.position = position;
        this.points = points;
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

    @Override
    public int getPoints() {
        return points;
    }


    public Bullet shoot() {
        return new Bullet(position.getX(), position.getY() + 1);
    }

    public boolean hit(int bulletX, int bulletY){
        return (position.getX() <= bulletX && bulletX <= position.getX() + 1) &&
                (position.getY() <= bulletY && bulletY <= position.getY() + 1);
    }


}
