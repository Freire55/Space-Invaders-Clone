package org.example.model;

import org.example.utils.Position;

import java.util.ArrayList;
import java.util.List;

public class Arena {
    private final int cols;
    private final int rows;
    private MonsterGroup monsterGroup;
    private int score;

    private final List<Block> blocks;
    private final List<Asteroid> asteroids;
    private final List<Bullet> monsterBullets;

    private Ship ship;
    private SpecialEnemy specialEnemy;
    private boolean gameOver = false;




    public Arena(int cols, int rows) {
        this.cols = cols;
        this.rows = rows;
        this.score = 0;

        this.ship = new Ship(new Position(cols / 2, rows - 2), 3);
        this.blocks = new ArrayList<>();
        this.monsterBullets = new ArrayList<>();
        this.specialEnemy = new SpecialEnemy();
        this.asteroids = new ArrayList<>();
        this.monsterGroup = new MonsterGroup(cols);

        initializeBlocks();
        initializeMonsters();
        initializeMovingObstacles();

    }

    private void initializeBlocks() {
        blocks.add(new Block(new Position(35, 45)));
        blocks.add(new Block(new Position(60, 45)));
        blocks.add(new Block(new Position(85, 45)));
        blocks.add(new Block(new Position(110, 45)));
    }

    public void monstersShootRandomly() {
        for (Monster monster : monsterGroup.getMonsters()) {
            if (Math.random() < 0.001) {
                monsterBullets.add(new Bullet(new Position(monster.getPosition().getX(), monster.getPosition().getY() + 1), Bullet.BulletType.MONSTER));
            }
        }
    }

    private void initializeMonsters() {
        for (int i = 30; i <= 120; i += 3) {
            MonsterX monsterX = new MonsterX(new Position(i, 10));
            MonsterY monsterY = new MonsterY(new Position(i, 15));
            MonsterZ monsterZ = new MonsterZ(new Position(i, 20));

            monsterGroup.addMonster(monsterX);
            monsterGroup.addMonster(monsterY);
            monsterGroup.addMonster(monsterZ);
        }



        specialEnemy = new SpecialEnemy();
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
        monsterGroup.updateMovement();
        monstersShootRandomly();
        checkCollisions();
        monsterBullets.forEach(Bullet::moveDown);
        checkCollisions();
        monsterBullets.removeIf(bullet -> bullet.getPosition().getY() >= rows);

        if (monsterGroup.isEmpty()) initializeMonsters();
        if (ship.getLives() <= 0) gameOver = true;


        specialEnemy.update(cols);

        for (Asteroid asteroid : asteroids) {
            asteroid.update(cols);
        }
    }


    public void checkCollisions() {
        List<Bullet> bulletsToRemove = new ArrayList<>();
        List<Block> blocksToRemove = new ArrayList<>();
        List<Bullet> monsterBulletToRemove = new ArrayList<>();




        for (Bullet bullet : ship.getBullets()) {
            List<Entity> entities = initializeEntities();
            for (Entity entity : entities) {
                if (entity.hit(bullet)){
                    bulletsToRemove.add(bullet);
                    switch (entity) {
                        case Block block -> {
                            block.remove(blocks);
                        }
                        case Monster monster -> {
                            monster.remove(monsterGroup.getMonsters());
                            increaseScore(monster);
                        }

                        case SpecialEnemy spe -> {
                            increaseScore(spe);
                        }

                        default -> {}
                    }
                }
            }
        }

        for (Bullet monsterBullet : monsterBullets) {
            for (Block block : blocks) {
                if (block.hit(monsterBullet)) {
                    monsterBulletToRemove.add(monsterBullet);
                    if (block.isEmpty()) {
                        blocksToRemove.add(block);
                    }
                    break;
                }
            }

            if (ship.hit(monsterBullet)) {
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
    }


    public void restartGame() {
        gameOver = false;
        score = 0;
        ship = new Ship(new Position(cols / 2, rows - 2), 3);
        blocks.clear();
        monsterGroup.getMonsters().clear();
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

    public List<Entity> initializeEntities(){
        List<Entity> entities = new ArrayList<>();
        entities.addAll(asteroids);
        entities.addAll(monsterGroup.getMonsters());
        entities.addAll(blocks);
        entities.addAll(monsterBullets);
        return entities;
    }

    public int getCols() { return cols; }
    public int getRows() { return rows; }
    public int getScore() { return score; }
    public Ship getShip() { return ship; }
    public List<Block> getBlocks() { return blocks; }
    public List<Monster> getMonsters() { return monsterGroup.getMonsters(); }
    public List<Bullet> getMonsterBullets() { return monsterBullets; }
    public List<Asteroid> getMovingObstacles() { return asteroids; }
    public SpecialEnemy getSpecialEnemy() { return specialEnemy; }
}