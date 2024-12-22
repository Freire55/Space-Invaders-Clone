package org.example.model;

import org.example.utils.Position;

import java.util.ArrayList;
import java.util.List;

public class Arena {
    private final int cols;
    private final int rows;
    private int score;

    private final List<Block> blocks;
    private final List<Asteroid> asteroids;
    private final List<Bullet> monsterBullets;
    private final List<Monster> monsters;
    private final List<Enemy> enemies;

    private Ship ship;
    private SpecialEnemy specialEnemy;
    private boolean gameOver = false;

    private int monsterSCounter = 0;
    private int monsterSAppearInterval;
    private static final int MIN_MONSTER_S_INTERVAL = 100;
    private static final int MAX_MONSTER_S_INTERVAL = 300;
    private int monsterMoveCounter = 0;
    private static final int MONSTER_MOVE_DELAY = 10;
    private boolean monstersMovingRight = true;
    private int monsterStep = 1;

    public Arena(int cols, int rows) {
        this.cols = cols;
        this.rows = rows;
        this.score = 0;

        this.ship = new Ship(cols / 2, rows - 2, 3);
        this.blocks = new ArrayList<>();
        this.monsterBullets = new ArrayList<>();
        this.monsters = new ArrayList<>();
        this.enemies = new ArrayList<>();
        this.specialEnemy = new SpecialEnemy();
        this.asteroids = new ArrayList<>();

        initializeBlocks();
        initializeMonsters();
        initializeMovingObstacles();

        monsterSAppearInterval = MIN_MONSTER_S_INTERVAL + (int)(Math.random() * (MAX_MONSTER_S_INTERVAL - MIN_MONSTER_S_INTERVAL));
    }

    private void initializeBlocks() {
        blocks.add(new Block(35, 45));
        blocks.add(new Block(60, 45));
        blocks.add(new Block(85, 45));
        blocks.add(new Block(110, 45));
    }

    public void monstersShootRandomly() {
        for (Monster monster : monsters) {
            if (Math.random() < 0.001) {
                monsterBullets.add(new Bullet(monster.getPosition().getX(), monster.getPosition().getY(), Bullet.BulletType.MONSTER));
            }
        }
    }

    private void initializeMonsters() {
        for (int i = 30; i <= 120; i += 3) {
            monsters.add(new MonsterX(new Position(i, 10)));
            monsters.add(new MonsterY(new Position(i, 15)));
            monsters.add(new MonsterZ(new Position(i, 20)));
        }

        specialEnemy = new SpecialEnemy();
        enemies.addAll(monsters);
        enemies.add(specialEnemy);
    }

    private void initializeMovingObstacles() {
        asteroids.add(new Asteroid(new Position(10, 30), true, 1));
        asteroids.add(new Asteroid(new Position(50, 25), false, 2));
        asteroids.add(new Asteroid(new Position(10, 35), true, 3));
        asteroids.add(new Asteroid(new Position(50, 40), false, 1));
    }

    public void update() {
        if (gameOver) return;

        ship.updateBullets();
        updateMonsters();
        monstersShootRandomly();
        checkCollisions();
        monsterBullets.forEach(Bullet::moveDown);
        checkCollisions();
        monsterBullets.removeIf(bullet -> bullet.getPosition().getY() >= rows);

        if (monsters.isEmpty()) initializeMonsters();
        if (ship.getLives() <= 0) gameOver = true;


        updateSpecialEnemy();

        for (Asteroid obstacle : asteroids) {
            obstacle.update(cols);
            if (obstacle.collidesWith(ship.getPosition())) {
                ship.takeDamage();
            }
        }
    }

    public void updateMonsters() {
        if (++monsterMoveCounter < MONSTER_MOVE_DELAY) return;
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
                monster.getPosition().setX(monster.getPosition().getX() + (monstersMovingRight ? monsterStep : -monsterStep));
            }
        }
    }


    private void updateSpecialEnemy() {
        if (!specialEnemy.isActive() && ++monsterSCounter >= monsterSAppearInterval) {
            boolean startFromLeft = Math.random() < 0.5; // Randomly choose side
            int startX = startFromLeft ? 0 : cols - 1;
            specialEnemy.activate(startX, startFromLeft);

            // Reset counter and set a new random interval
            monsterSCounter = 0;
            monsterSAppearInterval = MIN_MONSTER_S_INTERVAL +
                    (int)(Math.random() * (MAX_MONSTER_S_INTERVAL - MIN_MONSTER_S_INTERVAL));
        }

        specialEnemy.update();
    }

    private boolean isBulletCollidingWithMonster(Bullet bullet, Monster monster) {
        Position bulletPos = bullet.getPosition();
        Position monsterPos = monster.getPosition();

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

    public void checkCollisions() {
        List<Bullet> bulletsToRemove = new ArrayList<>();
        List<Block> blocksToRemove = new ArrayList<>();
        List<Bullet> monsterBulletToRemove = new ArrayList<>();
        List<Monster> monstersToRemove = new ArrayList<>();

        for (Bullet bullet : ship.getBullets()) {
            for (Block block : blocks) {
                if (block.hit(bullet.getPosition().getX(), bullet.getPosition().getY())) {
                    bulletsToRemove.add(bullet);
                    if (block.isEmpty()) {
                        blocksToRemove.add(block);
                    }
                    break;
                }
            }

            for (Monster monster : monsters) {
                if (isBulletCollidingWithMonster(bullet, monster)) {
                    bulletsToRemove.add(bullet);
                    monstersToRemove.add(monster);
                    increaseScore(monster);
                    break;
                }
            }

            for (Asteroid obstacle : asteroids) {
                if (obstacle.getPosition().getX() == bullet.getPosition().getX() &&
                        obstacle.getPosition().getY() == bullet.getPosition().getY()) {
                    bulletsToRemove.add(bullet);
                    break;
                }
            }

            if (specialEnemy.isActive() && specialEnemy.hit(bullet.getPosition().getX(), bullet.getPosition().getY())) {
                bulletsToRemove.add(bullet);
                increaseScore(specialEnemy);
            }

            for (Bullet monsterBullet : monsterBullets) {
                if (bullet.getPosition().getX() == monsterBullet.getPosition().getX()
                        && bullet.getPosition().getY() == monsterBullet.getPosition().getY()) {
                    bulletsToRemove.add(bullet);
                    monsterBulletToRemove.add(monsterBullet);
                    break;
                }
            }
        }

        for (Bullet monsterBullet : monsterBullets) {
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
        monsterBullets.removeAll(monsterBulletToRemove);
        blocks.removeAll(blocksToRemove);
        monsters.removeAll(monstersToRemove);
    }


    public void restartGame() {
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


    public void increaseScore(Enemy enemy) {
        if (enemy != null) {
            score += enemy.getPoints();
        }
    }

    public void setGameOver(boolean state) {
        this.gameOver = state;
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

    public boolean isGameOver() {
        return gameOver;
    }

    public int getCols() { return cols; }
    public int getRows() { return rows; }
    public int getScore() { return score; }
    public Ship getShip() { return ship; }
    public List<Block> getBlocks() { return blocks; }
    public List<Monster> getMonsters() { return monsters; }
    public List<Bullet> getMonsterBullets() { return monsterBullets; }
    public List<Asteroid> getMovingObstacles() { return asteroids; }
    public SpecialEnemy getSpecialEnemy() { return specialEnemy; }
}