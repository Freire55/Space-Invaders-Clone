package org.example;


import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

public class BulletTest {

    private Bullet getBullet() {
        return new Bullet(5, 5);
    }

    @Test
    public void testMoveUp() {
        Bullet bullet = getBullet();
        bullet.moveUp();

        Assertions.assertEquals(4, bullet.getPosition().getY());
    }

    @Test
    public void testMoveDown() {
        Bullet bullet = getBullet();
        bullet.moveDown();

        Assertions.assertEquals(6, bullet.getPosition().getY());
    }
}
