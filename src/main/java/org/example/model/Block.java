package org.example.model;

import org.example.utils.Position;

public class Block {
    Position position;
    private final int width = 4;
    private final int height = 4;
    private String[] lines;

    public Block(int x, int y) {
        this.position = new Position(x, y);
        this.lines = new String[] {
                "█████████",
                "█████████",
                "███   ███",
                "██     ██"
        };
    }

    public boolean hit(int bulletX, int bulletY) {
        int relativeX = bulletX - getPosition().getX();
        int relativeY = bulletY - getPosition().getY();

        if (relativeY >= 0 && relativeY < lines.length) {
            String line = lines[relativeY];
            if (relativeX >= 0 && relativeX < line.length() && line.charAt(relativeX) == '█') {
                lines[relativeY] = line.substring(0, relativeX) + '░' + line.substring(relativeX + 1);
                return true;
            } else if (relativeX >= 0 && relativeX < line.length() && line.charAt(relativeX) == '░') {
                lines[relativeY] = line.substring(0, relativeX) + ' ' + line.substring(relativeX + 1);
                return true;
            }
        }
        return false;
    }

    public boolean isEmpty() {
        for (String line : lines) {
            for (char c : line.toCharArray()) {
                if (c == '█') {
                    return false;
                }
            }
        }
        return true;
    }

    // Getters
    public Position getPosition() {
        return this.position;
    }

    public int getHeight() {
        return this.height;
    }

    public int getWidth() {
        return this.width;
    }

    public String[] getLines() {
        return this.lines;
    }
}