package org.example.tests.ViewerTests;

import org.example.model.SpecialEnemy;
import org.example.utils.Position; // Assuming Position is your abstraction
import org.example.viewer.game.SpecialEnemyViewer;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.TerminalPosition;
import org.junit.jupiter.api.*;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

class SpecialEnemyViewerTest {

    private SpecialEnemyViewer specialEnemyViewer;
    private SpecialEnemy enemyMock;
    private TextGraphics graphicsMock;
    private Position positionMock;

    @BeforeEach
    void setUp() {
        specialEnemyViewer = new SpecialEnemyViewer();
        enemyMock = mock(SpecialEnemy.class);
        graphicsMock = mock(TextGraphics.class);
        positionMock = mock(Position.class);
    }

    @Test
    void testDrawActiveEnemy() {
        when(enemyMock.isActive()).thenReturn(true);
        when(enemyMock.getPosition()).thenReturn(positionMock);
        when(positionMock.getX()).thenReturn(5);
        when(positionMock.getY()).thenReturn(5);

        specialEnemyViewer.draw(enemyMock, graphicsMock);

        verify(graphicsMock).setForegroundColor(TextColor.Factory.fromString("#FFD700"));
        verify(graphicsMock).putString(new TerminalPosition(5, 5), "S");
        verifyNoMoreInteractions(graphicsMock);
    }

    @Test
    void testDrawInactiveEnemy() {
        when(enemyMock.isActive()).thenReturn(false);

        specialEnemyViewer.draw(enemyMock, graphicsMock);

        verifyNoInteractions(graphicsMock);
    }

    @Test
    void testDrawWithNullEnemy() {
        assertThrows(NullPointerException.class, () -> {
            specialEnemyViewer.draw(null, graphicsMock);
        });
    }

    @Test
    void testDrawWithNullGraphics() {
        when(enemyMock.isActive()).thenReturn(true);
        when(enemyMock.getPosition()).thenReturn(positionMock);
        when(positionMock.getX()).thenReturn(5);
        when(positionMock.getY()).thenReturn(5);

        assertThrows(NullPointerException.class, () -> {
            specialEnemyViewer.draw(enemyMock, null);
        });
    }

    @Test
    void testDrawWithNullPosition() {
        when(enemyMock.isActive()).thenReturn(true);
        when(enemyMock.getPosition()).thenReturn(null);

        assertThrows(NullPointerException.class, () -> {
            specialEnemyViewer.draw(enemyMock, graphicsMock);
        });
    }
}
