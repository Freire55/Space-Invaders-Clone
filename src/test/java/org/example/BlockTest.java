package org.example;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class BlockTest {

    private String[] expectedShape() {
        return new String[]{
                "█████",
                "█████",
                "██   ██",
                "█     █"
        };
    }

    @Test
    public void testConstructor() {
        Block block = new Block(15, 45);
        String[] designed = block.getLines(); // Get the lines from the block

        String[] expected = expectedShape();
        for (int i = 0; i < expected.length; i++) {
            Assertions.assertEquals(expected[i], designed[i]);
        }
    }

    @Test
    public void testIsEmpty() {
        Block block = new Block(15, 45);

        Assertions.assertFalse(block.isEmpty());

        // Simulate hitting all parts of the block
        String[] lines = block.getLines();
        for (int i = 0; i < lines.length; i++) {
            lines[i] = lines[i].replace('█', ' '); // Replace all characters with spaces
        }

        Assertions.assertTrue(block.isEmpty());
    }

    @Test
    public void testHit() {
        Block block = new Block(15, 45);

        Assertions.assertFalse(block.isEmpty());

        // Test a hit
        boolean hitResult = block.hit(15, 45); // A bullet hits the top-left corner
        Assertions.assertTrue(hitResult);

        String[] lines = block.getLines();
        Assertions.assertEquals(" ████", lines[0]); // Top-left block should now be empty

        // Test a miss
        boolean missResult = block.hit(10, 40); // A bullet misses the block
        Assertions.assertFalse(missResult);
    }
}
