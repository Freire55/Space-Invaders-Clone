package org.example.tests.ViewerTests;

import org.example.viewer.menu.MenuViewer;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.TerminalPosition;
import com.googlecode.lanterna.TerminalSize;
import org.junit.jupiter.api.*;
import org.mockito.*;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

class MenuViewerTest {

    private MenuViewer menuViewer;
    private TextGraphics graphicsMock;

    @BeforeEach
    void setUp() {
        graphicsMock = mock(TextGraphics.class);
    }

    @Test
    void testDrawMenuValidDimensions() {
        int cols = 80;
        int rows = 24;
        menuViewer = new MenuViewer(cols, rows);

        menuViewer.draw(graphicsMock);

        verify(graphicsMock).setBackgroundColor(TextColor.Factory.fromString("#000000"));
        verify(graphicsMock).fillRectangle(
                new TerminalPosition(0, 0),
                new TerminalSize(cols, rows),
                ' '
        );

        verify(graphicsMock).setForegroundColor(TextColor.Factory.fromString("#FFFFFF"));
        verify(graphicsMock).putString(cols / 2 - 5, rows / 2 - 2, "MAIN MENU");
        verify(graphicsMock).putString(cols / 2 - 10, rows / 2, "1 - Start Game");
        verify(graphicsMock).putString(cols / 2 - 10, rows / 2 + 1, "Q - Quit Game");
    }

    @Test
    void testDrawWithNullGraphics() {
        int cols = 80;
        int rows = 24;
        menuViewer = new MenuViewer(cols, rows);

        assertThrows(NullPointerException.class, () -> menuViewer.draw(null));
    }

    @Test
    void testDrawWithZeroDimensions() {
        int cols = 0;
        int rows = 0;
        menuViewer = new MenuViewer(cols, rows);

        menuViewer.draw(graphicsMock);

        verify(graphicsMock).setBackgroundColor(TextColor.Factory.fromString("#000000"));
        verify(graphicsMock).fillRectangle(
                new TerminalPosition(0, 0),
                new TerminalSize(0, 0),
                ' '
        );

        verify(graphicsMock, never()).putString(anyInt(), anyInt(), anyString());
    }

    @Test
    void testDrawWithNegativeDimensions() {
        int cols = -10;
        int rows = -5;
        menuViewer = new MenuViewer(cols, rows);

        menuViewer.draw(graphicsMock);

        verify(graphicsMock).setBackgroundColor(TextColor.Factory.fromString("#000000"));
        verify(graphicsMock).fillRectangle(
                new TerminalPosition(0, 0),
                new TerminalSize(0, 0),
                ' '
        );

        verify(graphicsMock, never()).putString(anyInt(), anyInt(), anyString());
    }
}
