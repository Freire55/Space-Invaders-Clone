package org.example.model;

public class Block {
    private final int x;
    private final int y;
    private final int width = 4;
    private final int height = 4;
    private String[] lines;

    public Block(int x, int y) {
        this.x = x;
        this.y = y;
        this.lines = new String[] {
                "█████████",
                "█████████",
                "███   ███",
                "██     ██"
        };
    }

    public boolean hit(int bulletX, int bulletY) {
        int relativeX = bulletX - x;
        int relativeY = bulletY - y;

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
    public int getX() {
        return this.x;
    }

    public int getY() {
        return this.y;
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