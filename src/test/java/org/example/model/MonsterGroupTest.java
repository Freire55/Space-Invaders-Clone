package org.example.model;

import org.example.utils.Position;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MonsterGroupTest {

    private MonsterGroup monsterGroup;
    private Monster monster1;
    private Monster monster2;
    private Position position1;
    private Position position2;
    private final int cols = 10;

    @BeforeEach
    void setUp() {
        monsterGroup = new MonsterGroup(cols);

        position1 = new Position(1, 1);
        position2 = new Position(8, 1);

        monster1 = new MonsterX(position1);
        monster2 = new MonsterX(position2);

        monsterGroup.addMonster(monster1);
        monsterGroup.addMonster(monster2);
    }

    @Test
    void testAddMonster() {
        assertEquals(2, monsterGroup.getMonsters().size());
        monsterGroup.addMonster(new MonsterX(new Position(5, 5)));
        assertEquals(3, monsterGroup.getMonsters().size());
    }

    @Test
    void testRemoveMonster() {
        monsterGroup.removeMonster(monster1);

        assertEquals(1, monsterGroup.getMonsters().size());
        assertFalse(monsterGroup.getMonsters().contains(monster1));
    }

    @Test
    void testIsEmpty() {
        assertFalse(monsterGroup.isEmpty());

        monsterGroup.removeMonster(monster1);
        monsterGroup.removeMonster(monster2);

        assertTrue(monsterGroup.isEmpty());
    }
}
