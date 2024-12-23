package org.example.tests.ModelTests;

import org.example.model.Arena;
import org.example.model.Asteroid;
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
    void testMonsterShooting() {
        int initialBulletCount = arena.getMonsterBullets().size();
        arena.monstersShootRandomly();
        assertTrue(arena.getMonsterBullets().size() >= initialBulletCount);
    }

    @Test
    void testAsteroidsMovement() {
        Asteroid asteroid = arena.getMovingObstacles().getFirst();
        int initialX = asteroid.getPosition().getX();
        asteroid.update(arena.getCols());
        assertNotEquals(initialX, asteroid.getPosition().getX());
    }
}
