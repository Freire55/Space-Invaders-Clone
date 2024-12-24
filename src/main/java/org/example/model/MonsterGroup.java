package org.example.model;

import java.util.ArrayList;
import java.util.List;

public class MonsterGroup implements MonsterComponent{
    private List<Monster> children = new ArrayList<>();
    private boolean movingRight = true;
    private int step = 1;
    private int cols;
    private int monsterMoveCounter = 0;
    private static final int MONSTER_MOVE_DELAY = 10;

    public MonsterGroup(int cols) {
        this.cols = cols;
    }

    public void addMonster(Monster monster) {
        children.add(monster);
    }

    @Override
    public void update(int arenaWidth) {
        if (++monsterMoveCounter < MONSTER_MOVE_DELAY) return;
        monsterMoveCounter = 0;
        boolean reverseDirection = false;

        for (Monster monster : children) {
            int nextX = monster.getPosition().getX() + (movingRight ? step : -step);
            if (nextX <= 0 || nextX >= cols - 1) {
                reverseDirection = true;
                break;
            }
        }

        if (reverseDirection) {
            movingRight = !movingRight;
            for (Monster monster : children) {
                monster.getPosition().setY(monster.getPosition().getY() + 1);
            }
        } else {
            for (Monster monster : children) {
                monster.getPosition().setX(monster.getPosition().getX() + (movingRight ? step : -step));
            }
        }
    }

    @Override
    public boolean hit(Bullet bullet) {
        for (MonsterComponent child : children) {
            if (child.hit(bullet)) {
                return true;
            }
        }
        return false;
    }

    public List<Monster> getMonsters() {
        return children;
    }

    public void removeMonster(Monster monster) {
        children.remove(monster);
    }

    public boolean isEmpty() {
        return children.isEmpty();
    }

}
