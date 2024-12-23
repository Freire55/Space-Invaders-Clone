package org.example.tests.ModelTests;

import org.example.model.Bullet;
import org.example.model.Monster;
import org.example.utils.Position;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class MonsterTest {

    private Monster monster;
    private Position position;

    @BeforeEach
    void setUp() {
        position = mock(Position.class);
        when(position.getX()).thenReturn(5);
        when(position.getY()).thenReturn(5);

        monster = new Monster(position, 10) {};
    }

    @Test
    void testMove() {
        monster.move(3, 2);

        verify(position).setX(8);
        verify(position).setY(7);
    }

    @Test
    void testGetPoints() {
        assertEquals(10, monster.getPoints());
    }

    @Test
    void testShoot() {
        Bullet bullet = monster.shoot();
        Position bulletPosition = bullet.getPosition();

        assertEquals(5, bulletPosition.getX());
        assertEquals(6, bulletPosition.getY());
    }

    @Test
    void testHit() {
        when(position.getX()).thenReturn(5);
        when(position.getY()).thenReturn(5);

        boolean hit = monster.hit(new Bullet(new Position(5, 5), Bullet.BulletType.SHIP));
        assertTrue(hit);

        hit = monster.hit(new Bullet(new Position(6,7), Bullet.BulletType.SHIP));
        assertFalse(hit);
    }
}
