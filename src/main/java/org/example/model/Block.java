package org.example.model;

import org.example.utils.Position;

import java.util.List;

public class Block extends ArenaElement implements Entity, RemovableObject<Block> {
    private final int width = 4;
    private final int height = 4;
    private String[] lines;

    public Block(Position position) {
        super(position);
        this.lines = new String[] {
                "█████████",
                "█████████",
                "███   ███",
                "██     ██"
        };
    }

    public Block(Position position, List<String> lines) {
        super(position);
        this.lines = lines.toArray(new String[0]);
    }

    @Override
    public boolean hit(Bullet bullet) {
        int bulletX = bullet.getPosition().getX();
        int bulletY = bullet.getPosition().getY();

        int relativeX = bulletX - this.getPosition().getX();
        int relativeY = bulletY - this.getPosition().getY();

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

    @Override
    public void remove(List<Block> blocks){
        if (this.isEmpty()) {
            blocks.remove(this);
        }
    }

    public boolean isEmpty() {
        for (String line : lines) {
            for (int i = 0; i < line.length(); i++) {
                char c = line.charAt(i);
                if (c == '█') {
                    return false;
                }
            }
        }
        return true;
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