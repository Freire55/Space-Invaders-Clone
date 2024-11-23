package org.example;

import com.googlecode.lanterna.graphics.TextGraphics;

    public class Bullet {
        private int x;
        private int y;
        private final char representation = '|';

        public Bullet(int startX, int startY) {
            this.x = startX;
            this.y = startY;
        }

        public void moveUp() {
            y--;
        }

        public void draw(TextGraphics graphics) {
            graphics.putString(x, y, String.valueOf(representation));
        }

        public int getX() {
            return x;
        }

        public int getY() {
            return y;
        }
    }
