package org.example;


import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

public class MonsterTest {

    @Test
    public void testShoot(){
        Arena arena = new Arena(140, 60);
        Monster monster = arena.getMonsters().get(0);
        List<Bullet> mb = arena.getMonsterBullets();
        mb.add(monster.shoot());


        Assertions.assertEquals(1, mb.size());
    }




}
