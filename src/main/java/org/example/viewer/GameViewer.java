package org.example.viewer;

import org.example.model.Arena;
import com.googlecode.lanterna.graphics.TextGraphics;

public class GameViewer {
    private final BlockViewer blockViewer = new BlockViewer();
    private final BulletViewer bulletViewer = new BulletViewer();
    private final MonsterViewer monsterViewer = new MonsterViewer();
    private final MovingObstacleViewer obstacleViewer = new MovingObstacleViewer();
    private final ShipViewer shipViewer = new ShipViewer();
    private final SpecialEnemyViewer specialEnemyViewer = new SpecialEnemyViewer();

    public void draw(Arena arena, TextGraphics graphics) {
        for (var block : arena.getBlocks()) {
            blockViewer.draw(block, graphics);
        }
        for (var bullet : arena.getMonsterBullets()) {
            bulletViewer.draw(bullet, graphics);
        }
        for (var monster : arena.getMonsters()) {
            monsterViewer.draw(monster, graphics);
        }
        for (var obstacle : arena.getMovingObstacles()) {
            obstacleViewer.draw(obstacle, graphics);
        }
        specialEnemyViewer.draw(arena.getSpecialEnemy(), graphics);
        shipViewer.draw(arena.getShip(), graphics);
    }
}