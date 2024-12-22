package org.example.model;

public interface Obstacle extends ArenaElement {
    boolean hit(int bulletX, int bulletY);
}
