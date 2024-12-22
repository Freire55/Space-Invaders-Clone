package org.example.model;

import com.googlecode.lanterna.graphics.TextGraphics;
import org.example.utils.Position;

public interface ArenaElement {
    Position getPosition();
    void setPosition(Position position);
}
