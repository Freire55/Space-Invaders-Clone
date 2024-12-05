package org.example;


import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

public class ShipTest {

    private Ship getShip(){
        return new Ship(70, 58, 3);
    }


    @Test
    public void testMoveLeft(){
        Ship ship = getShip();
        ship.moveLeft();

        Assertions.assertEquals(69, ship.getPosition().getX());
    }

    @Test
    public void testMoveRight(){
        Ship ship = getShip();
        ship.moveRight(140);

        Assertions.assertEquals(71, ship.getPosition().getX());
    }


    @Test
    public void testShoot() {
        Ship ship = getShip();
        ship.shoot();

        Assertions.assertEquals(1, ship.getBullets().size());

        Bullet bullet = ship.getBullets().get(0);

        Assertions.assertEquals(70, bullet.getPosition().getX());
        Assertions.assertEquals(57, bullet.getPosition().getY());
    }

    @Test
    public void testUpdateBullet(){
        Ship ship = getShip();
        ship.shoot();

        ship.updateBullets();

        Assertions.assertEquals(1, ship.getBullets().size());

        Bullet bullet = ship.getBullets().get(0);

        Assertions.assertEquals(70, bullet.getPosition().getX());
        Assertions.assertEquals(56, bullet.getPosition().getY());

    }
}
