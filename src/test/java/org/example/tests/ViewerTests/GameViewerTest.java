package org.example.tests.ViewerTests;

import org.example.model.*;
import org.example.utils.Position;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.TerminalPosition;
import com.googlecode.lanterna.TerminalSize;

import org.example.viewer.game.GameViewer;
import org.junit.jupiter.api.*;
import org.mockito.*;

import java.util.List;

import static org.mockito.Mockito.*;

class GameViewerTest {

    private MockedStatic<TextColor.Factory> textColorFactoryMock;

    @Mock private Arena arenaMock;
    @Mock private TextGraphics graphicsMock;
    @Mock private Ship shipMock;
    @Mock private SpecialEnemy specialEnemyMock;
    @Mock private Block blockMock;
    @Mock private Monster monsterMock;
    @Mock private Bullet bulletMock;
    @Mock private Asteroid asteroidMock;

    private GameViewer gameViewer;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        gameViewer = new GameViewer(arenaMock);

        textColorFactoryMock = Mockito.mockStatic(TextColor.Factory.class);
        textColorFactoryMock.when(() -> TextColor.Factory.fromString("#00FF00"))
                .thenReturn(TextColor.ANSI.GREEN);

        when(arenaMock.getCols()).thenReturn(140);
        when(arenaMock.getRows()).thenReturn(60);
        when(arenaMock.getScore()).thenReturn(100);
        when(arenaMock.getShip()).thenReturn(shipMock);
        when(shipMock.getLives()).thenReturn(3);

        when(blockMock.getPosition()).thenReturn(new Position(5, 5));
        when(blockMock.getLines()).thenReturn(new String[]{"#####", "#####"});
        when(arenaMock.getBlocks()).thenReturn(List.of(blockMock));

        when(monsterMock.getPosition()).thenReturn(new Position(10, 10));
        when(arenaMock.getMonsters()).thenReturn(List.of(monsterMock));

        when(bulletMock.getPosition()).thenReturn(new Position(15, 15));
        when(bulletMock.getType()).thenReturn(Bullet.BulletType.SHIP);
        when(arenaMock.getShip()).thenReturn(shipMock);
        when(shipMock.getBullets()).thenReturn(List.of(bulletMock));
        when(arenaMock.getMonsterBullets()).thenReturn(List.of(bulletMock));

        when(asteroidMock.getPosition()).thenReturn(new Position(20, 20));
        when(arenaMock.getMovingObstacles()).thenReturn(List.of(asteroidMock));

        when(specialEnemyMock.getPosition()).thenReturn(new Position(25, 5));
        when(specialEnemyMock.isActive()).thenReturn(true);
        when(arenaMock.getSpecialEnemy()).thenReturn(specialEnemyMock);

        when(shipMock.getPosition()).thenReturn(new Position(30, 50));

        doAnswer(invocation -> null).when(graphicsMock).fillRectangle(
                any(TerminalPosition.class),
                any(TerminalSize.class),
                anyChar()
        );

        doAnswer(invocation -> null).when(graphicsMock).putString(
                any(TerminalPosition.class),
                anyString()
        );

        doAnswer(invocation -> null).when(graphicsMock).setBackgroundColor(any(TextColor.class));
        doAnswer(invocation -> null).when(graphicsMock).setForegroundColor(any(TextColor.class));
    }

    @AfterEach
    void tearDown() {
        if (textColorFactoryMock != null) {
            textColorFactoryMock.close();
        }
    }

    @Test
    @DisplayName("Draw: Renders the background correctly")
    void draw_BackgroundCorrectly() {
        gameViewer.draw(graphicsMock);

        verify(graphicsMock, times(1)).setBackgroundColor(TextColor.Factory.fromString("#111111"));
        verify(graphicsMock, times(1)).fillRectangle(new TerminalPosition(0, 0), new TerminalSize(140, 60), ' ');
    }

    @Test
    @DisplayName("Draw: Renders the score and lives")
    void draw_ScoreAndLives() {
        gameViewer.draw(graphicsMock);

        verify(graphicsMock, times(5)).setForegroundColor(TextColor.Factory.fromString("#ffffff"));
        verify(graphicsMock, times(1)).putString(new TerminalPosition(10, 0), "SCORE: 100");
        verify(graphicsMock, times(1)).putString(new TerminalPosition(30, 0), "LIVES: 3");
    }

    @Test
    @DisplayName("Draw: Renders all blocks")
    void draw_Blocks() {
        gameViewer.draw(graphicsMock);

        verify(blockMock, times(2)).getPosition();
    }

    @Test
    @DisplayName("Draw: Renders all monsters")
    void draw_Monsters() {
        gameViewer.draw(graphicsMock);

        verify(monsterMock, times(2)).getPosition();
    }

    @Test
    @DisplayName("Draw: Renders ship bullets")
    void draw_ShipBullets() {
        gameViewer.draw(graphicsMock);

        verify(bulletMock, atLeastOnce()).getPosition();
        verify(bulletMock, atLeastOnce()).getType();
    }

    @Test
    @DisplayName("Draw: Renders monster bullets")
    void draw_MonsterBullets() {
        gameViewer.draw(graphicsMock);

        verify(bulletMock, atLeastOnce()).getPosition();
        verify(bulletMock, atLeastOnce()).getType();
    }

    @Test
    @DisplayName("Draw: Renders moving obstacles (Asteroids)")
    void draw_Asteroids() {
        gameViewer.draw(graphicsMock);

        verify(asteroidMock, times(2)).getPosition();
    }

    @Test
    @DisplayName("Draw: Renders special enemy")
    void draw_SpecialEnemy() {
        gameViewer.draw(graphicsMock);

        verify(specialEnemyMock, times(2)).getPosition();
        verify(specialEnemyMock, times(1)).isActive();
    }

    @Test
    @DisplayName("Draw: Renders the ship")
    void draw_Ship() {
        gameViewer.draw(graphicsMock);

        verify(shipMock, times(8)).getPosition();
    }
}