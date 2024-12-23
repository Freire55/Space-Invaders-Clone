package org.example.tests.ViewerTests;

import org.example.model.Ship;
import org.example.utils.Position;
import org.example.viewer.game.ShipViewer;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.TerminalPosition;
import org.junit.jupiter.api.*;
import org.mockito.*;

import static org.mockito.Mockito.*;

class ShipViewerTest {

    private ShipViewer shipViewer;
    private Ship shipMock;
    private TextGraphics graphicsMock;

    @BeforeEach
    void setUp() {
        shipViewer = new ShipViewer();
        shipMock = mock(Ship.class);
        graphicsMock = mock(TextGraphics.class);
    }

    @Test
    void testDrawShipCorrectly() {
        when(shipMock.getPosition()).thenReturn(new Position(10, 10));

        shipViewer.draw(shipMock, graphicsMock);

        verify(graphicsMock).setForegroundColor(TextColor.Factory.fromString("#00FFFF"));

        String[] expectedRepresentation = {
                "  ▀█▀ ▀ ▀█▀  ",
                " ▄█▄█▄█▄█▄█▄ ",
                "  ▄███████▄  ",
                "   ▄▄███▄▄   "
        };

        for (int i = 0; i < expectedRepresentation.length; i++) {
            verify(graphicsMock).putString(
                    new TerminalPosition(4, 10 - i),
                    expectedRepresentation[i]
            );
        }

        verifyNoMoreInteractions(graphicsMock);
    }

    @Test
    void testDrawWithNullShip() {
        Assertions.assertThrows(NullPointerException.class, () -> {
            shipViewer.draw(null, graphicsMock);
        });
    }

    @Test
    void testDrawWithNullGraphics() {
        when(shipMock.getPosition()).thenReturn(new Position(10, 10));

        Assertions.assertThrows(NullPointerException.class, () -> {
            shipViewer.draw(shipMock, null);
        });
    }

    @Test
    void testDrawWithShipHavingNullPosition() {
        when(shipMock.getPosition()).thenReturn(null);

        Assertions.assertThrows(NullPointerException.class, () -> {
            shipViewer.draw(shipMock, graphicsMock);
        });
    }
}
