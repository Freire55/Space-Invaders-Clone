package org.example;

import com.googlecode.lanterna.graphics.TextGraphics;

public interface Enemy {
    Position getPosition();
    void setPosition(Position position);
    void draw(TextGraphics graphics);
}
