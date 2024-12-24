package org.example.tests.ModelTests;

import org.example.model.Bullet;
import org.example.utils.Position;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BulletTest {

    private Bullet shipBullet;
    private Bullet monsterBullet;

    @BeforeEach
    void setUp() {
        shipBullet = new Bullet(new Position(5, 5), Bullet.BulletType.SHIP);
        monsterBullet = new Bullet(new Position(5, 5), Bullet.BulletType.MONSTER);
    }

    @Test
    void testBulletType() {
        assertEquals(Bullet.BulletType.SHIP, shipBullet.getType());
        assertEquals(Bullet.BulletType.MONSTER, monsterBullet.getType());
    }

    @Test
    void testMoveUp() {
        Position previousPosition = shipBullet.getPosition();
        shipBullet.moveUp();
        Position newPosition = shipBullet.getPosition();

        assertEquals(5, previousPosition.getX());
        assertEquals(5, previousPosition.getY());
        assertEquals(5, newPosition.getX());
        assertEquals(4, newPosition.getY());
    }

    @Test
    void testMoveDown() {
        Position previousPosition = monsterBullet.getPosition();
        monsterBullet.moveDown();
        Position newPosition = monsterBullet.getPosition();

        assertEquals(5, previousPosition.getX());
        assertEquals(5, previousPosition.getY());
        assertEquals(5, newPosition.getX());
        assertEquals(6, newPosition.getY());
    }

    @Test
    void testSetAndGetType() {
        shipBullet.setType(Bullet.BulletType.MONSTER);
        monsterBullet.setType(Bullet.BulletType.SHIP);

        assertEquals(Bullet.BulletType.MONSTER, shipBullet.getType());
        assertEquals(Bullet.BulletType.SHIP, monsterBullet.getType());
    }

    @Test
    void testPreviousPosition() {
        shipBullet.moveUp();
        Position previousPosition = shipBullet.getPreviousPosition();

        assertEquals(5, previousPosition.getX());
        assertEquals(5, previousPosition.getY());
    }

    @Test
    void testInitialPosition() {
        Position initialShipPosition = shipBullet.getPosition();
        Position initialMonsterPosition = monsterBullet.getPosition();

        assertEquals(5, initialShipPosition.getX());
        assertEquals(5, initialShipPosition.getY());
        assertEquals(5, initialMonsterPosition.getX());
        assertEquals(5, initialMonsterPosition.getY());
    }
}
