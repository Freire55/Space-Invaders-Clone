package org.example.tests.ModelTests;

import org.example.model.Bullet;
import org.example.model.Ship;
import org.example.utils.Position;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ShipTest {
    private Ship ship;
    private final int initialLives = 3;

    @BeforeEach
    void setUp() {
        ship = new Ship(new Position(10, 50), initialLives);
    }

    @Test
    void testMoveLeft() {
        ship.moveLeft();
        assertEquals(9, ship.getPosition().getX());
    }

    @Test
    void testMoveLeftBoundary() {
        ship.getPosition().setX(0);
        ship.moveLeft();
        assertEquals(0, ship.getPosition().getX());
    }

    @Test
    void testMoveRight() {
        ship.moveRight(20);
        assertEquals(11, ship.getPosition().getX());
    }

    @Test
    void testMoveRightBoundary() {
        ship.getPosition().setX(19);
        ship.moveRight(20);
        assertEquals(19, ship.getPosition().getX());
    }

    @Test
    void testMoveRightBeyondBoundary() {
        ship.getPosition().setX(20);
        ship.moveRight(28);
        assertEquals(21, ship.getPosition().getX());
    }

    @Test
    void testMoveLeftBeyondBoundary() {
        ship.getPosition().setX(0);
        ship.moveLeft();
        assertEquals(0, ship.getPosition().getX());
    }

    @Test
    void testShoot() {
        ship.shoot();
        List<Bullet> bullets = ship.getBullets();
        assertEquals(1, bullets.size());
        Position expectedPosition = new Position(10, 46);
        Position actualPosition = bullets.get(0).getPosition();
        assertEquals(expectedPosition.getX(), actualPosition.getX());
        assertEquals(expectedPosition.getY(), actualPosition.getY());
    }

    @Test
    void testUpdateBullets_ship() {
        Bullet mockBullet = mock(Bullet.class);
        when(mockBullet.getType()).thenReturn(Bullet.BulletType.SHIP);

        Position mockPosition = mock(Position.class);
        when(mockBullet.getPosition()).thenReturn(mockPosition);
        when(mockPosition.getY()).thenReturn(5);

        ship.getBullets().add(mockBullet);
        ship.updateBullets();

        verify(mockBullet).moveUp();
        verify(mockPosition, times(2)).getY();
        assertEquals(1, ship.getBullets().size());
    }

    @Test
    void testUpdateBulletsMonsterBullet() {
        Bullet mockBullet = mock(Bullet.class);
        when(mockBullet.getType()).thenReturn(Bullet.BulletType.MONSTER);

        Position mockPosition = mock(Position.class);
        when(mockBullet.getPosition()).thenReturn(mockPosition);
        when(mockPosition.getY()).thenReturn(95);

        ship.getBullets().add(mockBullet);
        ship.updateBullets();

        verify(mockBullet).moveDown();
        verify(mockPosition, times(2)).getY();
        assertTrue(ship.getBullets().isEmpty());
    }

    @Test
    void testHit() {
        ship.getPosition().setX(10);
        ship.getPosition().setY(50);

        assertTrue(ship.hit(new Bullet(new Position(10, 50), Bullet.BulletType.MONSTER)));

        assertFalse(ship.hit(new Bullet(new Position(0, 0), Bullet.BulletType.MONSTER)));
    }

    @Test
    void testTakeDamage() {
        ship.takeDamage();
        assertEquals(initialLives - 1, ship.getLives());
    }

    @Test
    void testIsAlive() {
        assertTrue(ship.isAlive());

        ship.setLives(0);
        assertFalse(ship.isAlive());
    }

    @Test
    void testSetAndGetLives() {
        ship.setLives(5);
        assertEquals(5, ship.getLives());
    }

    @Test
    void testHitboxCollision() {
        Bullet bullet = new Bullet(new Position(10, 50), Bullet.BulletType.MONSTER);
        assertTrue(ship.hit(bullet));

        bullet = new Bullet(new Position(15, 50), Bullet.BulletType.MONSTER);
        assertFalse(ship.hit(bullet));
    }
}
