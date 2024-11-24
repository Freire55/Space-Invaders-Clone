package org.example;

import com.googlecode.lanterna.graphics.TextGraphics;

    public class Bullet {
        private int x;
        private int y;

        public Bullet(int startX, int startY) {
            this.x = startX;
            this.y = startY;
        }

        public void moveUp() {
            this.y -= 1;
        }

        public void moveDown(){
            this.y += 1;
        }

        public void draw(TextGraphics graphics) {
            char representation = '|';
            graphics.putString(x, y, String.valueOf(representation));
        }

        public int getX() {
            return x;
        }

        public int getY() {
            return y;
        }
        public void setX(int x){
            this.x = x;
        }
        public void setY(int y){
            this.y = y;
        }
    }
