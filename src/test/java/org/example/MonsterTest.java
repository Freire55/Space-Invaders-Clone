package org.example;


import org.example.model.Arena;
import org.example.model.Bullet;
import org.example.model.Monster;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.List;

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
