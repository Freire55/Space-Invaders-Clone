package org.example.viewer;

import org.example.model.*;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.TerminalPosition;
import com.googlecode.lanterna.TerminalSize;

public class ArenaViewer {
    private final Arena arena;
    private final BlockViewer blockViewer;
    private final MonsterViewer monsterViewer;
    private final BulletViewer bulletViewer;
    private final MovingObstacleViewer movingObstacleViewer;
    private final SpecialEnemyViewer specialEnemyViewer;
    private final ShipViewer shipViewer;

    public ArenaViewer(Arena arena) {
        this.arena = arena;
        this.blockViewer = new BlockViewer();
        this.monsterViewer = new MonsterViewer();
        this.bulletViewer = new BulletViewer();
        this.movingObstacleViewer = new MovingObstacleViewer();
        this.specialEnemyViewer = new SpecialEnemyViewer();
        this.shipViewer = new ShipViewer();
    }

    public void draw(TextGraphics graphics) {
        // Clear the arena background
        graphics.setBackgroundColor(TextColor.Factory.fromString("#111111"));
        graphics.fillRectangle(new TerminalPosition(0, 0), new TerminalSize(arena.getCols(), arena.getRows()), ' ');

        // Display Score and Lives
        graphics.setForegroundColor(TextColor.Factory.fromString("#ffffff"));
        graphics.putString(new TerminalPosition(10, 0), "SCORE: " + arena.getScore());
        graphics.putString(new TerminalPosition(30, 0), "LIVES: " + arena.getShip().getLives());

        // Draw Blocks
        for (Block block : arena.getBlocks()) {
            blockViewer.draw(block, graphics);
        }

        // Draw Monsters
        for (Monster monster : arena.getMonsters()) {
            monsterViewer.draw(monster, graphics);
        }

        // Draw Monster Bullets
        for (Bullet bullet : arena.getMonsterBullets()) {
            bulletViewer.draw(bullet, graphics);
        }

        // Draw Ship Bullets
        for (Bullet bullet : arena.getShip().getBullets()) {
            bulletViewer.draw(bullet, graphics);
        }

        // Draw Moving Obstacles
        for (MovingObstacle obstacle : arena.getMovingObstacles()) {
            movingObstacleViewer.draw(obstacle, graphics);
        }

        // Draw Special Enemy
        specialEnemyViewer.draw(arena.getSpecialEnemy(), graphics);

        // Draw Ship
        shipViewer.draw(arena.getShip(), graphics);
    }
}
