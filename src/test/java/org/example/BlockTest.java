package org.example;


import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;


public class BlockTest {

    private char[][] expectedShape() {

        return new char[][]{
                { 'X', 'X', 'X', 'X', 'X'},
                { 'X', 'X', 'X', 'X', 'X'},
                { 'X', 'X', 'X', 'X', 'X'},
        };
    }


    @Test
    public void TestConstructor() {
        Block block = new Block(15, 45, 5, 3);
        char[][] designed = block.getShape();

        char[][] expected = expectedShape();
        for (int i = 0; i < expected.length; i++) {
            Assertions.assertArrayEquals(expected[i], designed[i]);
        }
    }


    @Test
    public void testIsEmpty() {
            Block block = new Block(15, 45, 5, 3);


            Assertions.assertFalse(block.isEmpty());

            char[][] shape = block.getShape();
            for (int i = 0; i < shape.length; i++) {
                for (int j = 0; j < shape[i].length; j++) {
                    shape[i][j] = ' ';
                }
            }


            Assertions.assertTrue(block.isEmpty());

    }

//    @Test
//    public void testBlockConstructorWithMockito() {
//        Block mockBlock = Mockito.spy(new Block(15, 45, 5, 3));
//
//        char[][] designed = mockBlock.getShape();
//        char[][] expected = {
//                {'X', 'X', 'X', 'X', 'X'},
//                {'X', 'X', 'X', 'X', 'X'},
//                {'X', 'X', 'X', 'X', 'X'}
//        };
//
//        for (int i = 0; i < expected.length; i++) {
//            assertArrayEquals(expected[i], designed[i]);
//        }
//
//        verify(mockBlock).getShape();
//    }

//    @Test
//    public void testIsEmptyWithMockito() {
//        Block mockBlock = Mockito.spy(new Block(15, 45, 5, 3));
//
//        assertFalse(mockBlock.isEmpty());
//        verify(mockBlock).isEmpty();
//
//        char[][] shape = mockBlock.getShape();
//        for (int i = 0; i < shape.length; i++) {
//            for (int j = 0; j < shape[i].length; j++) {
//                shape[i][j] = ' ';
//            }
//        }
//
//        assertTrue(mockBlock.isEmpty());
//        verify(mockBlock, times(2)).isEmpty();
//    }



    @Test
    public void testHit() {
        Block block = new Block(15, 45, 5, 3);

        Assertions.assertFalse(block.isEmpty());

        boolean hitResult = block.hit(15, 45);
        Assertions.assertTrue(hitResult);

        char[][] shape = block.getShape();
        Assertions.assertEquals(' ', shape[0][0]);

        boolean missResult = block.hit(10, 40);
        Assertions.assertFalse(missResult);
    }

}
