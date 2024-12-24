package org.example.model;

import org.example.utils.Position;

import java.util.List;

public abstract class Monster extends ArenaElement implements Enemy, RemovableObject<Monster>, MonsterComponent {
    private final int points;

    public Monster(Position position, int points) {
        super(position);
        this.points = points;
    }

    public void move(int deltaX, int deltaY) {
        this.getPosition().setX(this.getPosition().getX() + deltaX);
        this.getPosition().setY(this.getPosition().getY() + deltaY);
    }


    @Override
    public int getPoints() {
        return points;
    }

    @Override
    public void update(int cols){}

    public Bullet shoot() {
        return new Bullet(new Position(this.getPosition().getX(), this.getPosition().getY() + 1), Bullet.BulletType.MONSTER);
    }


    @Override
    public boolean hit(Bullet bullet) {
        Position bulletPos = bullet.getPosition();
        Position monsterPos = this.getPosition();

        if (bulletPos.getX() == monsterPos.getX() && bulletPos.getY() == monsterPos.getY()) {
            return true;
        }

        if (bullet.getPreviousPosition() != null) {
            int startY = Math.min(bullet.getPreviousPosition().getY(), bulletPos.getY());
            int endY = Math.max(bullet.getPreviousPosition().getY(), bulletPos.getY());

            if (bulletPos.getX() == monsterPos.getX() && monsterPos.getY() >= startY && monsterPos.getY() <= endY) {
                return true;
            }
        }

        return false;
    }

    @Override
    public void remove(List<Monster> monsters){
        monsters.remove(this);
    }
}