package org.example.model;

import org.example.utils.Position;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BlockTest {

    private Block block;
    private Position initialPosition;

    @BeforeEach
    void setUp() {
        initialPosition = new Position(5, 5);  // Position of the block on the grid
        block = new Block(initialPosition);
    }

    @Test
    void testBlockInitialState() {
        // Test if the block's initial state is set correctly.
        String[] expectedLines = {
                "█████████",
                "█████████",
                "███   ███",
                "██     ██"
        };

        assertArrayEquals(expectedLines, block.getLines());
        assertEquals(4, block.getHeight());
        assertEquals(4, block.getWidth());
    }

    @Test
    void testHitOnBlock() {
        boolean hit = block.hit(5, 5);
        assertTrue(hit);
        assertEquals("░████████", block.getLines()[0]);

        hit = block.hit(6, 7);
        assertTrue(hit);
        assertEquals("█░█   ███", block.getLines()[2]);

        hit = block.hit(10, 10);
        assertFalse(hit);
    }


    @Test
    void testIsEmpty() {
        assertFalse(block.isEmpty());

        int[][] hitPositions = {
                {5, 5}, {6, 5}, {7, 5}, {8, 5}, {9, 5}, {10, 5}, {11, 5}, {12, 5}, {13, 5}, // Row 0
                {5, 6}, {6, 6}, {7, 6}, {8, 6}, {9, 6}, {10, 6}, {11, 6}, {12, 6}, {13, 6}, // Row 1
                {5, 7}, {6, 7}, {7, 7}, {11, 7}, {12, 7}, {13, 7},                          // Row 2
                {5, 8}, {6, 8}, {12, 8}, {13, 8}                                               // Row 3
        };


        for (int[] position : hitPositions) {
            block.hit(position[0], position[1]);
        }

        assertTrue(block.isEmpty());
    }

    @Test
    void testHitOnAlreadyHitBlock() {
        block.hit(5, 5);

        boolean hitAgain = block.hit(5, 5);

        assertTrue(hitAgain);
        assertEquals(" ████████", block.getLines()[0]);
    }

    @Test
    void testHitOutOfBlockBounds() {
        boolean hit = block.hit(20, 20);
    }
}
