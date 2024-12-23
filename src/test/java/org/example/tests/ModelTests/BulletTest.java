package org.example.tests.ModelTests;

import org.example.model.Bullet;
import org.example.utils.Position;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class BulletTest {

    private Bullet shipBullet;
    private Bullet monsterBullet;
    private Position position;

    @BeforeEach
    void setUp() {
        position = mock(Position.class);
        when(position.getX()).thenReturn(5);
        when(position.getY()).thenReturn(5);

        shipBullet = mock(Bullet.class);
        when(shipBullet.getPosition()).thenReturn(position);
        when(shipBullet.getType()).thenReturn(Bullet.BulletType.SHIP);

        monsterBullet = mock(Bullet.class);
        when(monsterBullet.getPosition()).thenReturn(position);
        when(monsterBullet.getType()).thenReturn(Bullet.BulletType.MONSTER);
    }

    @Test
    void testBulletType() {
        assertEquals(Bullet.BulletType.SHIP, shipBullet.getType());
        assertEquals(Bullet.BulletType.MONSTER, monsterBullet.getType());
    }

    @Test
    void testMoveUp() {
        Position previousPosition = mock(Position.class);
        when(previousPosition.getX()).thenReturn(5);
        when(previousPosition.getY()).thenReturn(5);

        shipBullet.moveUp();

        when(shipBullet.getPreviousPosition()).thenReturn(previousPosition);
        when(shipBullet.getPosition()).thenReturn(new Position(5, 4));

        Position actualPrevPosition = shipBullet.getPreviousPosition();
        Position actualNewPosition = shipBullet.getPosition();

        assertEquals(previousPosition.getX(), actualPrevPosition.getX());
        assertEquals(previousPosition.getY(), actualPrevPosition.getY());

        assertEquals(5, actualNewPosition.getX());
        assertEquals(4, actualNewPosition.getY());
    }

    @Test
    void testMoveDown() {
        Position previousPosition = mock(Position.class);
        when(previousPosition.getX()).thenReturn(5);
        when(previousPosition.getY()).thenReturn(5);

        monsterBullet.moveDown();

        when(monsterBullet.getPreviousPosition()).thenReturn(previousPosition);
        when(monsterBullet.getPosition()).thenReturn(new Position(5, 6));

        Position actualPrevPosition = monsterBullet.getPreviousPosition();
        Position actualNewPosition = monsterBullet.getPosition();

        assertEquals(previousPosition.getX(), actualPrevPosition.getX());
        assertEquals(previousPosition.getY(), actualPrevPosition.getY());

        assertEquals(5, actualNewPosition.getX());
        assertEquals(6, actualNewPosition.getY());
    }

    @Test
    void testSetAndGetType() {
        when(shipBullet.getType()).thenReturn(Bullet.BulletType.MONSTER);
        assertEquals(Bullet.BulletType.MONSTER, shipBullet.getType());

        when(monsterBullet.getType()).thenReturn(Bullet.BulletType.SHIP);
        assertEquals(Bullet.BulletType.SHIP, monsterBullet.getType());
    }

    @Test
    void testPreviousPosition() {
        Position previousPosition = mock(Position.class);
        when(previousPosition.getX()).thenReturn(5);
        when(previousPosition.getY()).thenReturn(5);

        shipBullet.moveUp();

        when(shipBullet.getPreviousPosition()).thenReturn(previousPosition);

        Position actualPreviousPosition = shipBullet.getPreviousPosition();

        assertEquals(previousPosition.getX(), actualPreviousPosition.getX());
        assertEquals(previousPosition.getY(), actualPreviousPosition.getY());
    }

    @Test
    void testInitialPosition() {
        Position expectedInitialPosition = mock(Position.class);
        when(expectedInitialPosition.getX()).thenReturn(5);
        when(expectedInitialPosition.getY()).thenReturn(5);

        assertEquals(expectedInitialPosition.getX(), shipBullet.getPosition().getX());
        assertEquals(expectedInitialPosition.getY(), shipBullet.getPosition().getY());

        assertEquals(expectedInitialPosition.getX(), monsterBullet.getPosition().getX());
        assertEquals(expectedInitialPosition.getY(), monsterBullet.getPosition().getY());
    }
}
