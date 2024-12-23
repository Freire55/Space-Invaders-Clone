package org.example.viewer.game;

import org.example.model.*;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.TerminalPosition;
import com.googlecode.lanterna.TerminalSize;
import org.example.viewer.Viewer;

public class GameViewer implements Viewer {
    private final Arena arena;
    private final BlockViewer blockViewer;
    private final MonsterViewer monsterViewer;
    private final BulletViewer bulletViewer;
    private final AsteroidViewer asteroidViewer;
    private final SpecialEnemyViewer specialEnemyViewer;
    private final ShipViewer shipViewer;

    public GameViewer(Arena arena) {
        this.arena = arena;
        this.blockViewer = new BlockViewer();
        this.monsterViewer = new MonsterViewer();
        this.bulletViewer = new BulletViewer();
        this.asteroidViewer = new AsteroidViewer();
        this.specialEnemyViewer = new SpecialEnemyViewer();
        this.shipViewer = new ShipViewer();
    }

    @Override
    public void draw(TextGraphics graphics) {
        graphics.setBackgroundColor(TextColor.Factory.fromString("#111111"));
        graphics.fillRectangle(new TerminalPosition(0, 0), new TerminalSize(arena.getCols(), arena.getRows()), ' ');

        graphics.setForegroundColor(TextColor.Factory.fromString("#ffffff"));
        graphics.putString(new TerminalPosition(10, 0), "SCORE: " + arena.getScore());
        graphics.putString(new TerminalPosition(30, 0), "LIVES: " + arena.getShip().getLives());

        for (Block block : arena.getBlocks()) {
            blockViewer.draw(block, graphics);
        }

        for (Monster monster : arena.getMonsters()) {
            monsterViewer.draw(monster, graphics);
        }

        for (Bullet bullet : arena.getShip().getBullets()) {
            bulletViewer.draw(bullet, graphics);
        }

        for (Bullet bullet : arena.getMonsterBullets()) {
            bulletViewer.draw(bullet, graphics);
        }

        for (Asteroid obstacle : arena.getMovingObstacles()) {
            asteroidViewer.draw(obstacle, graphics);
        }

        specialEnemyViewer.draw(arena.getSpecialEnemy(), graphics);

        shipViewer.draw(arena.getShip(), graphics);
    }
}
