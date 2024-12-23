package org.example.tests.ViewerTests;

import org.example.viewer.gameover.GameOverViewer;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.TerminalPosition;
import com.googlecode.lanterna.TerminalSize;
import org.junit.jupiter.api.*;
import org.mockito.*;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

class GameOverViewerTest {

    private GameOverViewer gameOverViewer;
    private TextGraphics graphicsMock;

    @BeforeEach
    void setUp() {
        gameOverViewer = new GameOverViewer();
        graphicsMock = mock(TextGraphics.class);
    }

    @Test
    void testDrawGameOverScreen() {
        int cols = 80;
        int rows = 25;

        gameOverViewer.draw(graphicsMock, cols, rows);

        verify(graphicsMock).setBackgroundColor(TextColor.Factory.fromString("#111111"));
        verify(graphicsMock).fillRectangle(
                new TerminalPosition(0, 0),
                new TerminalSize(cols, rows),
                ' '
        );

        verify(graphicsMock).setForegroundColor(TextColor.Factory.fromString("#ff0000"));
        verify(graphicsMock, atLeast(1)).putString(any(TerminalPosition.class), anyString());

        verify(graphicsMock).setForegroundColor(TextColor.Factory.fromString("#ffffff"));
        verify(graphicsMock).putString(new TerminalPosition(cols / 2 - 13, 40), "Press SPACE to play again.");
    }

    @Test
    void testDrawWithNullGraphics() {
        int cols = 80;
        int rows = 25;

        assertThrows(NullPointerException.class, () -> gameOverViewer.draw(null, cols, rows));
    }

    @Test
    void testDrawWithZeroDimensions() {
        int cols = 0;
        int rows = 0;

        gameOverViewer.draw(graphicsMock, cols, rows);

        verify(graphicsMock, never()).setBackgroundColor(any());
        verify(graphicsMock, never()).fillRectangle(any(), any(), anyChar());
    }

    @Test
    void testDrawWithNegativeDimensions() {
        int cols = -10;
        int rows = -5;

        gameOverViewer.draw(graphicsMock, cols, rows);

        verify(graphicsMock, never()).setBackgroundColor(any());
        verify(graphicsMock, never()).fillRectangle(any(), any(), anyChar());
    }
}
