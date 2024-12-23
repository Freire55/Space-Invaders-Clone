package org.example.tests.ViewerTests;

import org.example.model.Bullet;
import org.example.utils.Position;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.TerminalPosition;

import org.example.viewer.game.BulletViewer;
import org.junit.jupiter.api.*;
import org.mockito.*;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

class BulletViewerTest {

    @Mock
    private TextGraphics textGraphicsMock;

    @Mock
    private Bullet bulletMock;

    private BulletViewer bulletViewer;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        bulletViewer = new BulletViewer();
    }

    @Test
    @DisplayName("Draw: Ship bullet is drawn with green color")
    void draw_ShipBullet_DrawsGreen() {
        Position mockPosition = new Position(5, 10);

        when(bulletMock.getType()).thenReturn(Bullet.BulletType.SHIP);
        when(bulletMock.getPosition()).thenReturn(mockPosition);

        bulletViewer.draw(bulletMock, textGraphicsMock);

        verify(textGraphicsMock, times(1)).setForegroundColor(TextColor.Factory.fromString("#00FF00"));
        verify(textGraphicsMock, times(1)).putString(new TerminalPosition(5, 10), "|");
    }

    @Test
    @DisplayName("Draw: Monster bullet is drawn with red color")
    void draw_MonsterBullet_DrawsRed() {
        Position mockPosition = new Position(7, 15);

        when(bulletMock.getType()).thenReturn(Bullet.BulletType.MONSTER);
        when(bulletMock.getPosition()).thenReturn(mockPosition);

        bulletViewer.draw(bulletMock, textGraphicsMock);

        verify(textGraphicsMock, times(1)).setForegroundColor(TextColor.Factory.fromString("#FF0000"));
        verify(textGraphicsMock, times(1)).putString(new TerminalPosition(7, 15), "|");
    }

    @Test
    @DisplayName("Draw: Bullet with null type does not throw exception")
    void draw_NullBulletType_DoesNotThrowException() {
        Position mockPosition = new Position(0, 0);

        when(bulletMock.getType()).thenReturn(null);
        when(bulletMock.getPosition()).thenReturn(mockPosition);

        assertDoesNotThrow(() -> bulletViewer.draw(bulletMock, textGraphicsMock));
        verify(textGraphicsMock, times(1)).putString(new TerminalPosition(0, 0), "|");
    }
}
