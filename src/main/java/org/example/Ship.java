package org.example;

import com.googlecode.lanterna.screen.Screen;
import com.googlecode.lanterna.graphics.TextGraphics;

import java.util.ArrayList;
import java.util.List;

public class Ship {
    private int x;
    private int y;
    private int lives;
    private List<Bullet> bullets;

    public Ship(int startX, int startY, int lives) {
        this.x = startX;
        this.y = startY;
        this.lives = lives;
        this.bullets = new ArrayList<>();
    }

    public void draw(TextGraphics graphics) {
        String representation =
                "  ▀█▀ ▀ ▀█▀  \n" +
                " ▄█▄█▄█▄█▄█▄ \n" +
                "  ▄███████▄  \n" +
                "   ▄▄███▄▄   \n";
        ;
        String[] lines = representation.split("\n"); // Split into individual lines
        for (int i = 0; i < lines.length; i++) {
            graphics.putString(x-6, y - i, lines[i]); // Draw each line at the correct vertical position
        }
    }

    public void moveLeft() {
        if (x > 0) {
            x--;
        }
    }

    public void moveRight(int screenWidth) {
        if (x < screenWidth - 1) {
            x++;
        }
    }

    public void shoot() {
        bullets.add(new Bullet(x, y - 4));
    }

    public void updateBulletsWhenResized(double widthScale, double heightScale) {
        // Apply scaling to each bullet's position (no movement here, just resizing)
        bullets.forEach(bullet -> {
            bullet.setX((int) (bullet.getX() * widthScale));  // Scale bullet's X position
            bullet.setY((int) (bullet.getY() * heightScale));  // Scale bullet's Y position
        });
    }

    public void updateBullets() {
        bullets.forEach(bullet -> {
            bullet.moveUp();
        });
        bullets.removeIf(b -> b.getY() < 0);
    }


    public void drawBullets(TextGraphics graphics) {
        for (Bullet bullet : bullets) {
            bullet.draw(graphics);
        }
    }

    public void takeDamage() {
        lives--;
    }

    public boolean isAlive() {
        return lives > 0;
    }

    public int getLives() {
        return lives;
    }
    public void setPosition(int x, int y){
        this.x = x;
        this.y = y;
    }
    public int getX(){
        return this.x;
    }
    public int getY(){
        return this.y;
    }

    public List<Bullet> getBullets() {
        return bullets;
    }

    public void removeBullet(Bullet bullet) {
        bullets.remove(bullet);
    }
}