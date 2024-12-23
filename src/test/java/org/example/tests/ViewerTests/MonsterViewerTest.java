package org.example.tests.ViewerTests;

import org.example.model.Monster;
import org.example.model.MonsterX;
import org.example.model.MonsterY;
import org.example.model.MonsterZ;
import org.example.utils.Position;
import org.example.viewer.game.MonsterViewer;
import com.googlecode.lanterna.TerminalPosition;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockedStatic;
import org.mockito.junit.jupiter.MockitoExtension;
import org.junit.jupiter.api.extension.ExtendWith;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class MonsterViewerTest {

    private MonsterViewer monsterViewer;

    @Mock
    private TextGraphics graphicsMock;

    @Mock
    private MonsterX monsterXMock;

    @Mock
    private MonsterY monsterYMock;

    @Mock
    private MonsterZ monsterZMock;

    @Mock
    private Monster monsterMock;

    @Mock
    private Position positionMock;

    @BeforeEach
    void setUp() {
        monsterViewer = new MonsterViewer();
    }

    @Test
    void testDrawMonsterX() {
        when(monsterXMock.getPosition()).thenReturn(positionMock);
        when(positionMock.getX()).thenReturn(1);
        when(positionMock.getY()).thenReturn(1);

        try (MockedStatic<TextColor.Factory> factoryMock = mockStatic(TextColor.Factory.class)) {
            factoryMock.when(() -> TextColor.Factory.fromString("#FF4500"))
                    .thenReturn(TextColor.ANSI.RED);

            monsterViewer.draw(monsterXMock, graphicsMock);

            verify(graphicsMock).setForegroundColor(TextColor.ANSI.RED);
            verify(graphicsMock).putString(new TerminalPosition(1, 1), "X");
        }
    }

    @Test
    void testDrawMonsterY() {
        when(monsterYMock.getPosition()).thenReturn(positionMock);
        when(positionMock.getX()).thenReturn(2);
        when(positionMock.getY()).thenReturn(2);

        try (MockedStatic<TextColor.Factory> factoryMock = mockStatic(TextColor.Factory.class)) {
            factoryMock.when(() -> TextColor.Factory.fromString("#32CD32"))
                    .thenReturn(TextColor.ANSI.GREEN);

            monsterViewer.draw(monsterYMock, graphicsMock);

            verify(graphicsMock).setForegroundColor(TextColor.ANSI.GREEN);
            verify(graphicsMock).putString(new TerminalPosition(2, 2), "Y");
        }
    }

    @Test
    void testDrawMonsterZ() {
        when(monsterZMock.getPosition()).thenReturn(positionMock);
        when(positionMock.getX()).thenReturn(3);
        when(positionMock.getY()).thenReturn(3);

        try (MockedStatic<TextColor.Factory> factoryMock = mockStatic(TextColor.Factory.class)) {
            factoryMock.when(() -> TextColor.Factory.fromString("#1E90FF"))
                    .thenReturn(TextColor.ANSI.BLUE);

            monsterViewer.draw(monsterZMock, graphicsMock);

            verify(graphicsMock).setForegroundColor(TextColor.ANSI.BLUE);
            verify(graphicsMock).putString(new TerminalPosition(3, 3), "Z");
        }
    }

    @Test
    void testDrawUnknownMonster() {
        when(monsterMock.getPosition()).thenReturn(positionMock);
        when(positionMock.getX()).thenReturn(0);
        when(positionMock.getY()).thenReturn(0);

        try (MockedStatic<TextColor.Factory> factoryMock = mockStatic(TextColor.Factory.class)) {
            factoryMock.when(() -> TextColor.Factory.fromString(" ")).thenReturn(TextColor.ANSI.WHITE);

            monsterViewer.draw(monsterMock, graphicsMock);

            verify(graphicsMock).setForegroundColor(TextColor.ANSI.WHITE);
            verify(graphicsMock).putString(new TerminalPosition(0, 0), " ");
        }
    }

    @Test
    void testDrawWithNullMonster() {
        assertThrows(NullPointerException.class, () -> {
            monsterViewer.draw(null, graphicsMock);
        });
    }

    @Test
    void testDrawWithNullGraphics() {
        assertThrows(NullPointerException.class, () -> {
            monsterViewer.draw(monsterXMock, null);
        });
    }
}
