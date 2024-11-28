package org.example;

import com.googlecode.lanterna.TerminalPosition;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;

public class Block {
    private int x;
    private int y;
    private int width = 4;
    private int height=4;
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


    public void draw(TextGraphics graphics) {


        for (int i = 0; i < lines.length; i++) {
            graphics.putString(x, y + i, lines[i]);
        }
    }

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
