package org.example.tests.ModelTests;

import org.example.model.*;
import org.example.utils.Position;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ArenaTest {

    private Arena arena;

    @BeforeEach
    void setUp() {
        arena = new Arena(100, 60);
    }

    @Test
    void testInitialSetup() {
        assertNotNull(arena.getShip());
        assertNotNull(arena.getBlocks());
        assertNotNull(arena.getMonsters());
        assertNotNull(arena.getMovingObstacles());
        assertEquals(0, arena.getScore());
        assertFalse(arena.isGameOver());
    }

    @Test
    void testMoveShipLeft() {
        int initialX = arena.getShip().getPosition().getX();
        arena.moveShipLeft();
        assertTrue(arena.getShip().getPosition().getX() < initialX);
    }

    @Test
    void testMoveShipRight() {
        int initialX = arena.getShip().getPosition().getX();
        arena.moveShipRight();
        assertTrue(arena.getShip().getPosition().getX() > initialX);
    }

    @Test
    void testShootBullet() {
        int initialBulletCount = arena.getShip().getBullets().size();
        arena.shootBullet();
        assertEquals(initialBulletCount + 1, arena.getShip().getBullets().size());
    }

    @Test
    void testGameOver() {
        arena.getShip().setLives(0);
        arena.update();
        assertTrue(arena.isGameOver());
    }

    @Test
    void testRestartGame() {
        arena.getShip().setLives(0);
        arena.update();
        arena.restartGame();
        arena.update();
        assertFalse(arena.isGameOver());
        assertEquals(0, arena.getScore());
    }

    @Test
    void testAsteroidsMovement() {
        Asteroid asteroid = arena.getMovingObstacles().get(0);
        int initialX = asteroid.getPosition().getX();
        asteroid.update(arena.getCols());
        assertNotEquals(initialX, asteroid.getPosition().getX());
    }

    @Test
    void testMonsterGroupIsFullAfterClear() {
        arena.getMonsters().clear();
        arena.update();
        assertFalse(arena.getMonsters().isEmpty(), "Monsters should be reinitialized");
    }

    @Test
    void testShipBoundaries() {
        // Test ship movement beyond left boundary
        arena.moveShipLeft();
        int leftX = arena.getShip().getPosition().getX();
        assertTrue(leftX >= 0);

        // Test ship movement beyond right boundary
        for (int i = 0; i < 100; i++) {
            arena.moveShipRight();
        }
        int rightX = arena.getShip().getPosition().getX();
        assertTrue(rightX < arena.getCols());
    }

    @Test
    void testShipCollisionWithAsteroids() {
        Asteroid asteroid = arena.getMovingObstacles().getFirst();
        Position shipPosition = arena.getShip().getPosition();

        asteroid.setPosition(new Position(shipPosition.getX(), shipPosition.getY()));
        arena.checkCollisions();

        assertFalse(arena.getMovingObstacles().size() < 4);
    }

    @Test
    void testMonsterCollisionWithShip() {
        Bullet monsterBullet = new Bullet(new Position(arena.getShip().getPosition().getX(), arena.getShip().getPosition().getY() - 1), Bullet.BulletType.MONSTER);
        arena.getMonsterBullets().add(monsterBullet);
        arena.checkCollisions();

        assertTrue(arena.getShip().getLives() < 3);
    }
}
