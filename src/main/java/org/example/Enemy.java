package org.example;

import com.googlecode.lanterna.graphics.TextGraphics;

public interface Enemy {
    public int getPoints();
    public Position getPosition();
    public void setPosition(Position position);
    public abstract void draw(TextGraphics graphics);
    public boolean hit(int bulletX, int bulletY);
}
