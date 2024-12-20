package org.example;

import com.googlecode.lanterna.TerminalPosition;
import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;


import javax.swing.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Arena {
    private int cols;
    private int rows;
    private int score;

    private List<Block> blocks;
    private Ship ship;

    private List<Bullet> monsterBullets;
    private List<Enemy> enemies;
    private List<Monster> monsters;
    private GameOverScreen gameOverScreen;
    private boolean gameOver = false;

    private SpecialEnemy specialEnemy;
    private int monsterSCounter; // Timer for MonsterS appearance
    private static final int MONSTER_S_APPEAR_INTERVAL = 150;

    private int monsterMoveCounter = 0;
    private static final int MONSTER_MOVE_DELAY = 10;

    private boolean monstersMovingRight = true;
    private int monsterStep = 1;

    private List<MovingObstacle> movingObstacles;


    public Arena(int cols, int rows) {
        this.cols = cols;
        this.rows = rows;
        this.score = 0;
        ship = new Ship(cols / 2, rows - 2, 3);
        blocks = new ArrayList<>();
        this.monsterBullets = new ArrayList<>();
        this.monsters = new ArrayList<>();
        this.enemies = new ArrayList<>();
        this.specialEnemy = new SpecialEnemy();
        this.monsterSCounter = 0;
        this.gameOverScreen = new GameOverScreen(cols,rows);
        initializeBlocks();
        initializeMonsters();
        initializeMovingObstacles();
    }

    private void initializeBlocks() {
        blocks.add(new Block(35, 45));
        blocks.add(new Block(60, 45));
        blocks.add(new Block(85, 45));
        blocks.add(new Block(110, 45));
    }

    private void initializeMonsters() {
        Random random = new Random();
        int[] pointsOptions = {50, 100, 150, 200, 250};
        int points = pointsOptions[random.nextInt(pointsOptions.length)];

        monsters = new ArrayList<>();
        enemies = new ArrayList<>();

        for (int i = 30; i <= 120; i += 3) {
            MonsterX monsterX = new MonsterX(new Position(i, 10), 10);
            MonsterY monsterY = new MonsterY(new Position(i, 15), 20);
            MonsterZ monsterZ = new MonsterZ(new Position(i, 20), 40);

            monsters.add(monsterX);
            monsters.add(monsterY);
            monsters.add(monsterZ);

            enemies.add(monsterX);
            enemies.add(monsterY);
            enemies.add(monsterZ);
        }

        specialEnemy = new SpecialEnemy();
        enemies.add(specialEnemy);
    }

    private void initializeMovingObstacles() {
        movingObstacles = new ArrayList<>();
        movingObstacles.add(new MovingObstacle(new Position(10, 30), true, 1));
        movingObstacles.add(new MovingObstacle(new Position(50, 25), false, 2));
        movingObstacles.add(new MovingObstacle(new Position(10, 35), true, 3));
        movingObstacles.add(new MovingObstacle(new Position(50, 40), false, 1));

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
        if (gameOver) {
            return;
        }


        ship.updateBullets();
        updateMonsters();

        monstersShootRandomly();
        checkCollisions();
        monsterBullets.forEach(Bullet::moveDown);
        checkCollisions();
        monsterBullets.removeIf(bullet -> bullet.getPosition().getY() >= rows);
        if (monsters.isEmpty()){
            initializeMonsters();
        }
        if(ship.getLives() <= 0){
            gameOver = true;
        }

        updateSpecialEnemy();

        for (MovingObstacle obstacle : movingObstacles) {
            obstacle.update(cols);
            if (obstacle.collidesWith(ship.getPosition())) {
                ship.takeDamage();
            }
        }
    }

    public void updateMonsters() {
        monsterMoveCounter++;

        if (monsterMoveCounter < MONSTER_MOVE_DELAY) {
            return;
        }

        monsterMoveCounter = 0;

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

    public void checkCollisions() {
        List<Bullet> bulletsToRemove = new ArrayList<>();
        List<Block> blocksToRemove = new ArrayList<>();
        List<Bullet> monsterBulletToRemove = new ArrayList<>();
        List<Monster> monstersToRemove = new ArrayList<>();


        for (Bullet bullet : ship.getBullets()) {

            // BULLET WITH BLOCKS
            for (Block block : blocks) {
                if (block.hit(bullet.getPosition().getX(), bullet.getPosition().getY())) {
                    bulletsToRemove.add(bullet);
                    if (block.isEmpty()) {
                        blocksToRemove.add(block);
                    }
                    break;
                }
            }
            // BULLET WITH MONSTER
            for (Monster monster: monsters){
                if (monster.hit(bullet.getPosition().getX(), bullet.getPosition().getY() + 1)){
                    bulletsToRemove.add(bullet);
                    monstersToRemove.add(monster);
                    increaseScore(monster);
                    break;
                }
            }

            //BOTH TYPE OF BULLETS
            for (Bullet monsterBullet : monsterBullets){
                if (bullet.getPosition().getX()==monsterBullet.getPosition().getX() && bullet.getPosition().getY()==monsterBullet.getPosition().getY() - 1){
                    bulletsToRemove.add(bullet);
                    monsterBulletToRemove.add(monsterBullet);
                }
                break;
            }

            for (MovingObstacle movingObstacle : movingObstacles) {
                if ((movingObstacle.getPosition().getX()==bullet.getPosition().getX()) && ((movingObstacle.getPosition().getY()==bullet.getPosition().getY() - 1)||
                        (movingObstacle.getPosition().getY()==bullet.getPosition().getY()))){
                    bulletsToRemove.add(bullet);
                }
            }

            if (bullet.getPosition().getX()==specialEnemy.getPosition().getX() && bullet.getPosition().getY()==specialEnemy.getPosition().getY() - 1){
                increaseScore(specialEnemy);
                specialEnemy = new SpecialEnemy();
            }
        }

        for (Bullet monsterBullet : monsterBullets){
            // MONSTER BULLETS WITH BLOCKS
            for (Block block : blocks) {
                if (block.hit(monsterBullet.getPosition().getX(), monsterBullet.getPosition().getY())) {
                    monsterBulletToRemove.add(monsterBullet);
                    if (block.isEmpty()) {
                        blocksToRemove.add(block);
                    }
                    break;
                }
            }

            if (ship.hit(monsterBullet.getPosition().getX(), monsterBullet.getPosition().getY())) {
                ship.takeDamage();
                monsterBulletToRemove.add(monsterBullet);
                if (!ship.isAlive()) {
                    gameOver = true;
                }
            }
        }




        ship.getBullets().removeAll(bulletsToRemove);
        blocks.removeAll(blocksToRemove);
        monsterBullets.removeAll(monsterBulletToRemove);
        monsters.removeAll(monstersToRemove);

    }


    public void draw(TextGraphics graphics) {
        if (gameOver) {
            gameOverScreen.draw(graphics); // Draw the game over screen
            return;
        }

        graphics.setBackgroundColor(TextColor.Factory.fromString("#111111"));
        graphics.fillRectangle(new TerminalPosition(0, 0), new TerminalSize(cols, rows), ' ');

        graphics.setForegroundColor(TextColor.Factory.fromString("#ffffff"));
        graphics.putString(new TerminalPosition(10, 0), "SCORE: " + score);
        graphics.putString(new TerminalPosition(30, 0), "LIVES: " + ship.getLives());

        for (Block block : blocks) {
            block.draw(graphics);
        }
        for (Monster monster : monsters) {
            monster.draw(graphics);
        }

        for (Bullet bullet : monsterBullets) {
            bullet.draw(graphics);
        }

        for (MovingObstacle obstacle : movingObstacles) {
            obstacle.draw(graphics);
        }

        specialEnemy.draw(graphics);

        ship.draw(graphics);
        ship.drawBullets(graphics);

    }

    public void increaseScore(Enemy enemy){
        score+=enemy.getPoints();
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

    public boolean checkShipAndMonster() {
        int shipX = ship.getPosition().getX();
        int shipY = ship.getPosition().getY();
        int shipWidth = 12;
        int shipHeight = 4;

        for (Monster monster : monsters) {
            int monsterX = monster.getPosition().getX();
            int monsterY = monster.getPosition().getY();

            if (monsterX >= shipX && monsterX < shipX + shipWidth &&
                    monsterY >= shipY && monsterY < shipY + shipHeight) {
                return true;
            }
        }
        return false;
    }

    public void restartGame(KeyStroke key) {
        if (gameOverScreen.handleInput(key)) {
            gameOver = false;
            score = 0;
            ship = new Ship(cols / 2, rows - 2, 3);
            blocks.clear();
            monsters.clear();
            monsterBullets.clear();
            initializeBlocks();
            initializeMonsters();
            initializeMovingObstacles();
        }
    }
    public boolean isGameOver(){
        return gameOver;
    }
}
