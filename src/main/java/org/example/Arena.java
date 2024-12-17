package org.example;

import com.googlecode.lanterna.TerminalPosition;
import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;


import java.util.ArrayList;
import java.util.List;

public class Arena {
    private int cols;
    private int rows;
    private int score;

    private List<Block> blocks;
    private Ship ship;

    private List<Bullet> monsterBullets;
    private List<Enemy> enemies;
    private List<Monster> monsters;

    private SpecialEnemy specialEnemy;
    private int monsterSCounter; // Timer for MonsterS appearance
    private static final int MONSTER_S_APPEAR_INTERVAL = 300;

    private boolean monstersMovingRight = true;
    private int monsterStep = 1;


    public Arena(int cols, int rows) {
        this.cols = cols;
        this.rows = rows;
        this.score = 0;
        ship = new Ship(cols / 2, rows - 2, 3);
        blocks = new ArrayList<>();
        this.monsterBullets = new ArrayList<>();
        this.enemies = new ArrayList<>();
        this.specialEnemy = new SpecialEnemy();
        this.monsterSCounter = 0;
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
        for (int i = 30; i <= 120; i += 3) {
            enemies.add(new MonsterX(new Position(i, 10)));
            enemies.add(new MonsterY(new Position(i, 15)));
            enemies.add(new MonsterZ(new Position(i, 20)));
        }

        enemies.add(new SpecialEnemy());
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
        updateMonsters();

        monstersShootRandomly();
        checkCollisions(ship.getBullets());
        checkCollisions(monsterBullets);
        monsterBullets.forEach(Bullet::moveDown);
        monsterBullets.removeIf(bullet -> bullet.getPosition().getY() >= rows);

        updateSpecialEnemy();
    }

    public void updateMonsters() {
        boolean reverseDirection = false;

        for (Enemy enemy : enemies) {
            if (enemy instanceof Monster) {
                int nextX = ((Monster) enemy).getPosition().getX() + (monstersMovingRight ? monsterStep : -monsterStep);
                if (nextX <= 0 || nextX >= cols - 1) {
                    reverseDirection = true;
                    break;
                }
            }
        }

        if (reverseDirection) {
            monstersMovingRight = !monstersMovingRight;
            for (Enemy enemy : enemies) {
                if (enemy instanceof Monster) {
                    ((Monster) enemy).getPosition().setY(((Monster) enemy).getPosition().getY() + 1);
                }
            }
        } else {
            for (Enemy enemy : enemies) {
                if (enemy instanceof Monster) {
                    ((Monster) enemy).getPosition().setX(
                            ((Monster) enemy).getPosition().getX() + (monstersMovingRight ? monsterStep : -monsterStep)
                    );
                }
            }
        }
    }

    private void updateSpecialEnemy() {
        monsterSCounter++;

        if (monsterSCounter >= MONSTER_S_APPEAR_INTERVAL) {
            int startX = Math.random() < 0.5 ? 0 : cols - 1;
            boolean movingRight = startX == 0;
            specialEnemy.activate(startX, movingRight);
            monsterSCounter = 0;
        }

        specialEnemy.update();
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
        for (Enemy enemy : enemies) {
            if (enemy instanceof Monster) {
                ((Monster) enemy).draw(graphics);
            }

        }

        for (Bullet bullet : monsterBullets) {
            bullet.draw(graphics);
        }
        ship.draw(graphics);
        ship.drawBullets(graphics);

        specialEnemy.draw(graphics);
    }

    public void monstersShootRandomly() {
        for (Enemy enemy : enemies) {
            if (enemy instanceof Monster) {
                if (Math.random() < 0.001) {
                    monsterBullets.add(((Monster) enemy).shoot());
                }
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
