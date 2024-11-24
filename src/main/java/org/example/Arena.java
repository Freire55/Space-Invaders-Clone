package org.example;

import com.googlecode.lanterna.TerminalPosition;
import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;


import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Arena {
    private int cols;
    private int rows;
    private int score;

    private List<Block> blocks;
    private Ship ship;

    public Arena(int cols, int rows) {
        this.cols = cols;
        this.rows = rows;
        this.score = 0;

        ship = new Ship(cols / 2, rows - 2, 3);
        blocks = new ArrayList<>();
        initializeBlocks();
    }

    private void initializeBlocks() {
        blocks.add(new Block(15, 45, 5, 3));
        blocks.add(new Block(45, 45, 5, 3));
        blocks.add(new Block(80, 45, 5, 3));
        blocks.add(new Block(110, 45, 5, 3));
    }

    public int getCols() {
        return cols;
    }

    public int getRows() {
        return rows;
    }



    public void moveShipLeft() {
        ship.moveLeft();
    }

    public void moveShipRight() {
        ship.moveRight(cols);
    }

    public void shootBullet() {
        ship.shoot();
    }

    public void update() {
        ship.updateBullets();
        checkCollisions(ship.getBullets());
    }

    public void checkCollisions(List<Bullet> bullets) {
        List<Bullet> bulletsToRemove = new ArrayList<>();
        List<Block> blocksToRemove = new ArrayList<>();

        for (Bullet bullet : bullets) {
            for (Block block : blocks) {
                if (block.hit(bullet.getX(), bullet.getY())) {
                    bulletsToRemove.add(bullet);
                    if (block.isEmpty()) {
                        blocksToRemove.add(block);
                    }
                    break;
                }
            }
        }


        bullets.removeAll(bulletsToRemove);
        blocks.removeAll(blocksToRemove);
    }


    public void draw(TextGraphics graphics) {
        graphics.setBackgroundColor(TextColor.Factory.fromString("#111111"));
        graphics.fillRectangle(new TerminalPosition(0, 0), new TerminalSize(cols, rows), ' ');

        graphics.setForegroundColor(TextColor.Factory.fromString("#ffffff"));
        graphics.putString(new TerminalPosition(10, 10), "SCORE: " + score);

        for (Block block : blocks) {
            block.draw(graphics);
        }

        ship.draw(graphics);
        ship.drawBullets(graphics);
    }

    public List<Block> getBlocks() {
        return this.blocks;
    }
}
