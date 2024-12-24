package org.example.tests.ModelTests;

import org.example.model.Monster;
import org.example.model.MonsterGroup;
import org.example.utils.Position;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class MonsterGroupTest {

    private MonsterGroup monsterGroup;
    private Monster monster1;
    private Monster monster2;
    private Position position;

    @BeforeEach
    void setUp() {
        monsterGroup = new MonsterGroup(10);
        position = mock(Position.class);
        when(position.getX()).thenReturn(5);
        when(position.getY()).thenReturn(5);

        monster1 = mock(Monster.class);
        when(monster1.getPosition()).thenReturn(position);
        when(monster1.getPoints()).thenReturn(10);

        monster2 = mock(Monster.class);
        when(monster2.getPosition()).thenReturn(position);
        when(monster2.getPoints()).thenReturn(20);

        monsterGroup.addMonster(monster1);
        monsterGroup.addMonster(monster2);
    }

    @Test
    void testAddMonster() {
        Monster monster3 = mock(Monster.class);
        monsterGroup.addMonster(monster3);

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

    @Test
    void testUpdateMovementRight() {
        when(monster1.getPosition().getX()).thenReturn(5);
        when(monster2.getPosition().getX()).thenReturn(5);

        monsterGroup.update(10);


        verify(monster1).getPosition();
        verify(monster2).getPosition();
    }

    @Test
    void testUpdateMovementLeft() {
        when(monster1.getPosition().getX()).thenReturn(5);
        when(monster2.getPosition().getX()).thenReturn(5);

        monsterGroup.update(10);
        monsterGroup.update(10);

        verify(monster1).getPosition();
        verify(monster2).getPosition();
    }

    @Test
    void testUpdateMovementBoundary() {
        when(monster1.getPosition().getX()).thenReturn(0);
        when(monster2.getPosition().getX()).thenReturn(9);

        monsterGroup.update(10);

        verify(monster1).getPosition();
        verify(monster2).getPosition();
    }

    @Test
    void testMonsterMoveUp() {
        when(monster1.getPosition().getX()).thenReturn(0);
        when(monster2.getPosition().getX()).thenReturn(9);

        monsterGroup.update(10);
        monsterGroup.update(10);

        verify(monster1).getPosition();
        verify(monster2).getPosition();
    }


    @Test
    void testMonsterGroupMovementWithReverse() {
        when(monster1.getPosition().getX()).thenReturn(1);
        when(monster2.getPosition().getX()).thenReturn(8);

        monsterGroup.update(10);
        monsterGroup.update(10);

        verify(monster1).getPosition();
        verify(monster2).getPosition();
    }

    @Test
    void testGetMonsters() {
        assertEquals(2, monsterGroup.getMonsters().size());

        Monster monster3 = mock(Monster.class);
        monsterGroup.addMonster(monster3);

        assertEquals(3, monsterGroup.getMonsters().size());
    }

    @Test
    void testRemoveMonsterWhenEmpty() {
        monsterGroup.removeMonster(monster1);
        monsterGroup.removeMonster(monster2);

        assertTrue(monsterGroup.isEmpty());
        monsterGroup.removeMonster(monster1);

        assertTrue(monsterGroup.isEmpty());
    }
}
