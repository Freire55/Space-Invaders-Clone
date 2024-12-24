package org.example.tests.ModelTests;

import org.example.model.Bullet;
import org.example.model.SpecialEnemy;
import org.example.utils.Position;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class SpecialEnemyTest {

    private SpecialEnemy specialEnemy;

    @BeforeEach
    void setUp() {
        specialEnemy = new SpecialEnemy();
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
    void testHitDirectHit() {
        specialEnemy.activate(5, true);

        Bullet bullet = mock(Bullet.class);
        when(bullet.getPosition()).thenReturn(new Position(5, 5));
        when(bullet.getPreviousPosition()).thenReturn(null);

        boolean hit = specialEnemy.hit(bullet);

        assertTrue(hit);
        assertFalse(specialEnemy.isActive());
        assertEquals(5, specialEnemy.getPosition().getX());
    }

    @Test
    void testHitInRange() {
        specialEnemy.activate(5, true);

        Bullet bullet = mock(Bullet.class);
        when(bullet.getPosition()).thenReturn(new Position(5, 7));
        when(bullet.getPreviousPosition()).thenReturn(new Position(5, 3));

        boolean hit = specialEnemy.hit(bullet);

        assertTrue(hit);
        assertFalse(specialEnemy.isActive());
    }

    @Test
    void testHitMiss() {
        specialEnemy.activate(5, true);

        Bullet bullet = mock(Bullet.class);
        when(bullet.getPosition()).thenReturn(new Position(10, 7));

        boolean hit = specialEnemy.hit(bullet);

        assertFalse(hit);
        assertTrue(specialEnemy.isActive());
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
    void testHitOutsideRange() {
        specialEnemy.activate(10, true);

        Bullet bullet = mock(Bullet.class);
        when(bullet.getPosition()).thenReturn(new Position(12, 12));

        boolean hit = specialEnemy.hit(bullet);

        assertFalse(hit);
        assertTrue(specialEnemy.isActive());
    }

    @Test
    void testGetPoints() {
        int points = specialEnemy.getPoints();

        assertTrue(points == 50 || points == 100 || points == 150 || points == 200 || points == 250);
    }

    @Test
    void testUpdateDeactivationAtRightBoundary() {
        specialEnemy.activate(139, true);

        specialEnemy.update(140);
        specialEnemy.update(140);

        assertFalse(specialEnemy.isActive());
    }

    @Test
    void testUpdateDeactivationAtLeftBoundary() {
        specialEnemy.activate(1, false);

        specialEnemy.update(140);
        specialEnemy.update(140);

        assertFalse(specialEnemy.isActive());
    }


    @Test
    void testHitNoPassThrough() {
        specialEnemy.activate(10, true);

        Bullet bullet = mock(Bullet.class);
        when(bullet.getPosition()).thenReturn(new Position(12, 12));
        when(bullet.getPreviousPosition()).thenReturn(new Position(10, 10));

        boolean hit = specialEnemy.hit(bullet);

        assertFalse(hit);
        assertTrue(specialEnemy.isActive());
    }

    @Test
    void testSetPositionX() {
        Position initialPosition = specialEnemy.getPosition();
        assertNotNull(initialPosition);

        Position newPosition = new Position(10, initialPosition.getY());
        specialEnemy.setPosition(newPosition);

        assertEquals(10, specialEnemy.getPosition().getX());
        assertEquals(initialPosition.getY(), specialEnemy.getPosition().getY());
    }

    @Test
    void testSetPositionY() {
        Position initialPosition = specialEnemy.getPosition();
        assertNotNull(initialPosition);

        Position newPosition = new Position(initialPosition.getX(), 15);
        specialEnemy.setPosition(newPosition);

        assertEquals(initialPosition.getX(), specialEnemy.getPosition().getX());
        assertEquals(15, specialEnemy.getPosition().getY());
    }

    @Test
    void testSetPositionXNegative() {
        Position initialPosition = specialEnemy.getPosition();
        assertNotNull(initialPosition);

        Position newPosition = new Position(-10, initialPosition.getY());
        specialEnemy.setPosition(newPosition);

        assertEquals(-10, specialEnemy.getPosition().getX());
        assertEquals(initialPosition.getY(), specialEnemy.getPosition().getY());
    }

    @Test
    void testSetPositionYNegative() {
        Position initialPosition = specialEnemy.getPosition();
        assertNotNull(initialPosition);

        Position newPosition = new Position(initialPosition.getX(), -15);
        specialEnemy.setPosition(newPosition);

        assertEquals(initialPosition.getX(), specialEnemy.getPosition().getX());
        assertEquals(-15, specialEnemy.getPosition().getY());
    }


}
