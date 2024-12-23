package org.example.tests.ModelTests;

import org.example.model.Bullet;
import org.example.model.SpecialEnemy;
import org.example.utils.Position;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class   SpecialEnemyTest {

    private SpecialEnemy specialEnemy;
    private Position position;

    @BeforeEach
    void setUp() {
        specialEnemy = new SpecialEnemy();
        position = mock(Position.class);
        when(position.getY()).thenReturn(5);
    }

    @Test
    void testActivate() {
        specialEnemy.activate(10, true);

        assertTrue(specialEnemy.isActive());
        assertEquals(10, specialEnemy.getPosition().getX());
        assertEquals(5, specialEnemy.getPosition().getY());
    }

    @Test
    void testIsActive() {
        assertFalse(specialEnemy.isActive());
        specialEnemy.activate(10, true);
        assertTrue(specialEnemy.isActive());
    }

    @Test
    void testHit() {
        specialEnemy.activate(5, true);

        boolean hit = specialEnemy.hit(new Bullet(new Position(5,5), Bullet.BulletType.SHIP));
        assertTrue(hit);
        assertFalse(specialEnemy.isActive());
        assertEquals(5, specialEnemy.getPosition().getX());

        hit = specialEnemy.hit(new Bullet(new Position(10,7), Bullet.BulletType.SHIP));
        assertFalse(hit);
    }

    @Test
    void testUpdateMovementRight() {
        specialEnemy.activate(5, true);

        specialEnemy.update(140);
        assertEquals(5, specialEnemy.getPosition().getX());

        specialEnemy.update(140);
        assertEquals(6, specialEnemy.getPosition().getX());

        specialEnemy.update(140);
        specialEnemy.update(140);
        assertEquals(7, specialEnemy.getPosition().getX());
    }

    @Test
    void testUpdateMovementLeft() {
        specialEnemy.activate(5, false);

        specialEnemy.update(140);
        assertEquals(5, specialEnemy.getPosition().getX());

        specialEnemy.update(140);
        assertEquals(4, specialEnemy.getPosition().getX());

        specialEnemy.update(140);
        specialEnemy.update(140);
        assertEquals(3, specialEnemy.getPosition().getX());
    }

    @Test
    void testUpdateInactiveEnemy() {
        specialEnemy.update(140);
        assertEquals(-5, specialEnemy.getPosition().getX());

        specialEnemy.activate(10, true);
        specialEnemy.update(140);
        specialEnemy.update(140);
        assertEquals(11, specialEnemy.getPosition().getX());
        specialEnemy.hit(new Bullet(new Position(11,5), Bullet.BulletType.SHIP));

        specialEnemy.update(140);
        assertEquals(11, specialEnemy.getPosition().getX());
    }

    @Test
    void testHitOutsideRange() {
        specialEnemy.activate(10, true);

        boolean hit = specialEnemy.hit(new Bullet(new Position(12,12), Bullet.BulletType.SHIP));
        assertFalse(hit);
        assertTrue(specialEnemy.isActive());
    }
}
