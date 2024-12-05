package org.example;

import com.googlecode.lanterna.screen.Screen;
import com.googlecode.lanterna.graphics.TextGraphics;

import java.util.ArrayList;
import java.util.List;

public class Ship {
    private Position position;
    private int lives;
    private List<Bullet> bullets;

    public Ship(int startX, int startY, int lives) {
        this.position = new Position(startX, startY);
        this.lives = lives;
        this.bullets = new ArrayList<>();
    }

    public void draw(TextGraphics graphics) {  //desenho ascii
        String representation =
                "  ▀█▀ ▀ ▀█▀  \n" +
                " ▄█▄█▄█▄█▄█▄ \n" +
                "  ▄███████▄  \n" +
                "   ▄▄███▄▄   \n";
        ;
        String[] lines = representation.split("\n"); // Split into individual lines
        for (int i = 0; i < lines.length; i++) {
            graphics.putString(position.getX()-6, position.getY() - i, lines[i]); // Draw each line at the correct vertical position
        }
    }

    public void moveLeft() {
        if (position.getX() > 0) {
            position.setX(position.getX() - 1);
        }
    }

    public void moveRight(int screenWidth) {
        if (position.getX() < screenWidth - 1) {
            position.setX(position.getX() + 1);
        }
    }

    public void shoot() {
        bullets.add(new Bullet(position.getX(), position.getY()-4));
    }


    public void updateBullets() {
        bullets.forEach(bullet -> {
            bullet.moveUp();
        });
        bullets.removeIf(b -> b.getPosition().getY() < 0);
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

    public Position getPosition() {
        return position;
    }

    public List<Bullet> getBullets() {
        return bullets;
    }

}
