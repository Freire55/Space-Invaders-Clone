package org.example.model;

import org.example.utils.Position;

public abstract class ArenaElement {
    private Position position;

    public ArenaElement(Position position) {
        this.position = position;
    }

    public Position getPosition() {
        return position;
    }

    public void setPosition(Position position) {
        this.position = position;
    }
}
