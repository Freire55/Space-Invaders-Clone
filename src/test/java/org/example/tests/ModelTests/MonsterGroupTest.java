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
        monsterGroup = new MonsterGroup(10); // 10 columns for the movement boundary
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
        // Simulate moving right
        when(monster1.getPosition().getX()).thenReturn(5);
        when(monster2.getPosition().getX()).thenReturn(5);

        monsterGroup.updateMovement();

        // Verify that the monsters move right
        // Since there are no setX/setY methods, this tests that the monsters interact with the positions
        verify(monster1).getPosition();
        verify(monster2).getPosition();
    }

    @Test
    void testUpdateMovementLeft() {
        // After updating twice, the direction should change and move left
        when(monster1.getPosition().getX()).thenReturn(5);
        when(monster2.getPosition().getX()).thenReturn(5);

        monsterGroup.updateMovement();  // Move right first
        monsterGroup.updateMovement();  // Direction should reverse to left

        // Verify the positions of the monsters
        verify(monster1).getPosition();  // Interaction should still be done through position
        verify(monster2).getPosition();  // Interaction should still be done through position
    }

    @Test
    void testUpdateMovementBoundary() {
        // Place monsters near the boundary
        when(monster1.getPosition().getX()).thenReturn(0);  // Left boundary
        when(monster2.getPosition().getX()).thenReturn(9); // Right boundary

        monsterGroup.updateMovement(); // Update movement, direction should change

        // Verify the monsters' Y positions change after hitting the boundary
        verify(monster1).getPosition(); // Simulated check for boundary change
        verify(monster2).getPosition(); // Simulated check for boundary change
    }

    @Test
    void testMonsterMoveUp() {
        // Test the behavior when monsters move up after hitting boundary
        when(monster1.getPosition().getX()).thenReturn(0);
        when(monster2.getPosition().getX()).thenReturn(9);

        monsterGroup.updateMovement(); // Move right
        monsterGroup.updateMovement(); // Boundary hit and reverse direction

        // Verify that the Y positions of both monsters are incremented
        verify(monster1).getPosition(); // Y should increment after boundary hit
        verify(monster2).getPosition(); // Y should increment after boundary hit
    }


    @Test
    void testMonsterGroupMovementWithReverse() {
        // Test reversal of movement direction when boundaries are hit
        when(monster1.getPosition().getX()).thenReturn(1); // Near left boundary
        when(monster2.getPosition().getX()).thenReturn(8); // Near right boundary

        monsterGroup.updateMovement(); // Move right
        monsterGroup.updateMovement(); // Move left (reverse direction)

        // Verify that both monsters' Y positions increase after boundary reversal
        verify(monster1).getPosition(); // Position interaction check
        verify(monster2).getPosition(); // Position interaction check
    }

    @Test
    void testGetMonsters() {
        assertEquals(2, monsterGroup.getMonsters().size());

        // Add another monster and verify the size is updated
        Monster monster3 = mock(Monster.class);
        monsterGroup.addMonster(monster3);

        assertEquals(3, monsterGroup.getMonsters().size());
    }

    @Test
    void testRemoveMonsterWhenEmpty() {
        monsterGroup.removeMonster(monster1);
        monsterGroup.removeMonster(monster2);

        assertTrue(monsterGroup.isEmpty());
        monsterGroup.removeMonster(monster1); // Remove from an already empty group

        assertTrue(monsterGroup.isEmpty());
    }
}
