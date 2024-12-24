package org.example.tests.ModelTests;

import org.example.model.Asteroid;
import org.example.model.Bullet;
import org.example.utils.Position;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AsteroidTest {

    private Asteroid asteroid;
    private Position position;

    @BeforeEach
    void setUp() {
        position = new Position(5, 5);
        asteroid = new Asteroid(position, true, 2);
    }

    @Test
    void testUpdateMovingRight() {
        asteroid.update(10);
        assertEquals(7, asteroid.getPosition().getX());

        asteroid.update(10);
        assertEquals(9, asteroid.getPosition().getX());
    }

    @Test
    void testUpdateMovingLeft() {
        asteroid = new Asteroid(position, false, 2);
        asteroid.update(10);
        assertEquals(3, asteroid.getPosition().getX());

        asteroid.update(10);
        assertEquals(1, asteroid.getPosition().getX());
    }

    @Test
    void testChangeDirectionAtRightBoundary() {
        asteroid.update(10);
        asteroid.update(10);
        asteroid.update(10);
        assertEquals(7, asteroid.getPosition().getX());
    }

    @Test
    void testChangeDirectionAtLeftBoundary() {
        asteroid = new Asteroid(position, false, 2);
        asteroid.update(10);
        asteroid.update(10);
        asteroid.update(10);
        asteroid.update(10);
        assertEquals(1, asteroid.getPosition().getX());
    }

    @Test
    void testHit() {
        asteroid = new Asteroid(position, true, 2);
        boolean hit = asteroid.hit(new Bullet(new Position(5, 5), Bullet.BulletType.MONSTER));
        assertTrue(hit);

        hit = asteroid.hit(new Bullet(new Position(6, 6), Bullet.BulletType.MONSTER));
        assertFalse(hit);
    }

    @Test
    void testHitWithBulletMovingHorizontally() {
        asteroid = new Asteroid(position, true, 2);
        Bullet bullet = new Bullet(new Position(5, 5), Bullet.BulletType.MONSTER);
        assertTrue(asteroid.hit(bullet));
    }

    @Test
    void testNoHitWithBulletNotAtExactPosition() {
        asteroid = new Asteroid(position, true, 2);
        Bullet bullet = new Bullet(new Position(6, 6), Bullet.BulletType.MONSTER);
        assertFalse(asteroid.hit(bullet));
    }
}
