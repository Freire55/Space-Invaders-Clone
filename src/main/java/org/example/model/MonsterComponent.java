package org.example.model;

public interface MonsterComponent {
    void update(int arenaWidth);
    boolean hit(Bullet bullet);
}
