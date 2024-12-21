package org.example.model;

import org.example.utils.Position;

public interface Enemy {
    int getPoints();
    Position getPosition();
    void setPosition(Position position);
    boolean hit(int bulletX, int bulletY);
}