package org.example.model;
import com.googlecode.lanterna.graphics.TextGraphics;

import java.util.ArrayList;
import java.util.List;

public class MonsterGroup {
    private List<Monster> monsters;
    private boolean movingRight = true;
    private int step = 1;
    private int cols;
    private int monsterMoveCounter = 0;
    private static final int MONSTER_MOVE_DELAY = 10;

    public MonsterGroup(int cols) {
        this.monsters = new ArrayList<>();
        this.cols = cols;
    }

    public void addMonster(Monster monster) {
        monsters.add(monster);
    }

    public void updateMovement() {
        if (++monsterMoveCounter < MONSTER_MOVE_DELAY) return;
        monsterMoveCounter = 0;
        boolean reverseDirection = false;

        for (Monster monster : monsters) {
            int nextX = monster.getPosition().getX() + (movingRight ? step : -step);
            if (nextX <= 0 || nextX >= cols - 1) {
                reverseDirection = true;
                break;
            }
        }

        if (reverseDirection) {
            movingRight = !movingRight;
            for (Monster monster : monsters) {
                monster.getPosition().setY(monster.getPosition().getY() + 1);
            }
        } else {
            for (Monster monster : monsters) {
                monster.getPosition().setX(monster.getPosition().getX() + (movingRight ? step : -step));
            }
        }
    }

    public List<Monster> getMonsters() {
        return monsters;
    }

    public void removeMonster(Monster monster) {
        monsters.remove(monster);
    }

    public boolean isEmpty() {
        return monsters.isEmpty();
    }

}
