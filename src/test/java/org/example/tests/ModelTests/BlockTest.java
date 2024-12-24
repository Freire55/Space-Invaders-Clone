package org.example.tests.ModelTests;

import org.example.model.Block;
import org.example.model.Bullet;
import org.example.utils.Position;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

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
        boolean hit = block.hit(new Bullet(new Position(5,5), Bullet.BulletType.SHIP));
        assertTrue(hit);
        assertEquals("░████████", block.getLines()[0]);

        hit = block.hit(new Bullet(new Position(6,7), Bullet.BulletType.SHIP));
        assertTrue(hit);
        assertEquals("█░█   ███", block.getLines()[2]);

        hit = block.hit(new Bullet(new Position(10,10), Bullet.BulletType.SHIP));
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
            block.hit(new Bullet(new Position(position[0],position[1]), Bullet.BulletType.SHIP));
        }

        assertTrue(block.isEmpty());
    }

    @Test
    void testHitOnAlreadyHitBlock() {
        block.hit(new Bullet(new Position(5,5), Bullet.BulletType.SHIP));

        boolean hitAgain = block.hit(new Bullet(new Position(5,5), Bullet.BulletType.SHIP));

        assertTrue(hitAgain);
        assertEquals(" ████████", block.getLines()[0]);
    }

    @Test
    void testHitOutOfBlockBounds() {
        Block block = new Block(new Position(5, 5), Arrays.asList("#####", "#####"));
        Bullet bullet = new Bullet(new Position(20, 20), Bullet.BulletType.MONSTER);

        boolean hit = block.hit(bullet);

        assertFalse(hit, "Bullet outside the block bounds should not register as a hit");
    }
}
