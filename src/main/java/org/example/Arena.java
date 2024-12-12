package org.example;

import com.googlecode.lanterna.TerminalPosition;
import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;


import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Arena {
    private int cols;
    private int rows;
    private int score;

    private List<Block> blocks;
    private Ship ship;

    private List<Bullet> monsterBullets;
    private List<Monster> monsters;


    private boolean monstersMovingRight = true;
    private int monsterStep = 1;

    public Arena(int cols, int rows) {
        this.cols = cols;
        this.rows = rows;
        this.score = 0;
        ship = new Ship(cols / 2, rows - 2, 3);
        blocks = new ArrayList<>();
        this.monsterBullets = new ArrayList<>();
        this.monsters = new ArrayList<>();
        initializeBlocks();
        initializeMonsters();
    }

    private void initializeBlocks() {
        blocks.add(new Block(35, 45));
        blocks.add(new Block(60, 45));
        blocks.add(new Block(85, 45));
        blocks.add(new Block(110, 45));
    }

    private void initializeMonsters() {
        for (int i = 30; i <= 120; i+= 3){
            monsters.add(new MonsterX(new Position(i, 10)));
            monsters.add(new MonsterY(new Position(i, 15)));
            monsters.add(new MonsterZ(new Position(i, 20)));
        }
        monsters.add(new MonsterS(new Position(80, 5)));
    }

    public int getCols() {
        return cols;
    }

    public int getRows() {
        return rows;
    }


    public void moveShipLeft() {
        ship.moveLeft();
    }

    public void moveShipRight() {
        ship.moveRight(cols);
    }

    public void shootBullet() {
        ship.shoot();
    }

    public void update() {
        ship.updateBullets();
        checkCollisions(ship.getBullets());
        checkCollisions(monsterBullets);
        monsterBullets.forEach(Bullet::moveDown);
        monsterBullets.removeIf(bullet -> bullet.getPosition().getY() >= rows);
    }

    public void updateMonsters() {
        boolean reverseDirection = false;

        for (Monster monster : monsters) {
            int nextX = monster.getPosition().getX() + (monstersMovingRight ? monsterStep : -monsterStep);
            if (nextX <= 0 || nextX >= cols - 1) {
                reverseDirection = true;
                break;
            }
        }

        if (reverseDirection) {
            monstersMovingRight = !monstersMovingRight;
            for (Monster monster : monsters) {
                monster.getPosition().setY(monster.getPosition().getY() + 1);
            }
        } else {
            for (Monster monster : monsters) {
                monster.getPosition().setX(
                        monster.getPosition().getX() + (monstersMovingRight ? monsterStep : -monsterStep)
                );
            }
        }
    }

    public void checkCollisions(List<Bullet> bullets) {
        List<Bullet> bulletsToRemove = new ArrayList<>();
        List<Block> blocksToRemove = new ArrayList<>();

        for (Bullet bullet : bullets) {
            for (Block block : blocks) {
                if (block.hit(bullet.getPosition().getX(), bullet.getPosition().getY())) {
                    bulletsToRemove.add(bullet);
                    if (block.isEmpty()) {
                        blocksToRemove.add(block);
                    }
                    break;
                }
            }
        }

        bullets.removeAll(bulletsToRemove);
        blocks.removeAll(blocksToRemove);
    }


    public void draw(TextGraphics graphics) {
        graphics.setBackgroundColor(TextColor.Factory.fromString("#111111"));
        graphics.fillRectangle(new TerminalPosition(0, 0), new TerminalSize(cols, rows), ' ');

        graphics.setForegroundColor(TextColor.Factory.fromString("#ffffff"));
        graphics.putString(new TerminalPosition(10, 10), "SCORE: " + score);

        for (Block block : blocks) {
            block.draw(graphics);
        }
        for (Monster monster : monsters) {
            monster.draw(graphics);
        }
        for (Bullet bullet : monsterBullets) {
            bullet.draw(graphics);
        }
        ship.draw(graphics);
        ship.drawBullets(graphics);
    }

    public void monstersShootRandomly() {
        for (Monster monster : monsters) {
            if (Math.random() < 0.001) {
                monsterBullets.add(monster.shoot());
            }
        }
    }
    public List<Block> getBlocks() {
        return this.blocks;
    }

    public Ship getShip() {
        return this.ship;
    }

    public List<Monster> getMonsters() {
        return this.monsters;
    }

    public List<Bullet> getMonsterBullets() {
        return this.monsterBullets;
    }
}
