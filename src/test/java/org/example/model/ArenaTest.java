package org.example.model;

import org.example.utils.Position;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ArenaTest {

    private Arena arena;
    private final int cols = 100;
    private final int rows = 60;

    @BeforeEach
    void setUp() {
        arena = new Arena(cols, rows);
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

    @Test
    void testMonsterGroupIsFullAfterClear() {
        arena.getMonsters().clear();
        arena.update();

        assertFalse(arena.getMonsters().isEmpty());
    }
}
