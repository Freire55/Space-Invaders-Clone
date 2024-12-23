package org.example.tests.ViewerTests;

import org.example.model.Block;
import org.example.utils.Position;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.TerminalPosition;

import org.example.viewer.game.BlockViewer;
import org.junit.jupiter.api.*;
import org.mockito.*;

import static org.mockito.Mockito.*;

class BlockViewerTest {

    @Mock
    private TextGraphics textGraphicsMock;

    @Mock
    private Block blockMock;

    private BlockViewer blockViewer;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        blockViewer = new BlockViewer();
    }

    @Test
    @DisplayName("Draw: Block is drawn correctly with specified position, color, and lines")
    void draw_BlockDrawnCorrectly() {
        // Arrange
        Position mockPosition = new Position(5, 10);
        String[] mockLines = {"###", "###", "###"};

        when(blockMock.getPosition()).thenReturn(mockPosition);
        when(blockMock.getLines()).thenReturn(mockLines);

        // Act
        blockViewer.draw(blockMock, textGraphicsMock);

        // Assert
        verify(textGraphicsMock, times(1)).setForegroundColor(TextColor.Factory.fromString("#00FF00"));
        verify(textGraphicsMock, times(1)).putString(new TerminalPosition(5, 10), "###");
        verify(textGraphicsMock, times(1)).putString(new TerminalPosition(5, 11), "###");
        verify(textGraphicsMock, times(1)).putString(new TerminalPosition(5, 12), "###");
    }
}
