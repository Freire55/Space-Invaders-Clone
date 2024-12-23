package org.example.tests.ViewerTests;

import org.example.model.Asteroid;
import org.example.utils.Position;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.TerminalPosition;

import org.example.viewer.game.AsteroidViewer;
import org.junit.jupiter.api.*;
import org.mockito.*;

import static org.mockito.Mockito.*;

class AsteroidViewerTest {

    @Mock
    private TextGraphics textGraphicsMock;

    @Mock
    private Asteroid asteroidMock;

    private AsteroidViewer asteroidViewer;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        asteroidViewer = new AsteroidViewer();
    }

    @Test
    @DisplayName("Draw: Asteroid is drawn correctly with specified position and color")
    void draw_AsteroidDrawnCorrectly() {
        // Arrange
        Position mockPosition = new Position(5, 10);
        when(asteroidMock.getPosition()).thenReturn(mockPosition);

        // Act
        asteroidViewer.draw(asteroidMock, textGraphicsMock);

        // Assert
        verify(textGraphicsMock, times(1)).setForegroundColor(TextColor.Factory.fromString("#808080"));
        verify(textGraphicsMock, times(1)).putString(
                new TerminalPosition(5, 10),
                "O"
        );
    }
}
