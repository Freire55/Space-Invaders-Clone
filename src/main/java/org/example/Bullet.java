package org.example;

import com.googlecode.lanterna.graphics.TextGraphics;

    public class Bullet {
        private int x;
        private int y;
        private Position position;

        public Bullet(int startX, int startY) {
            this.position = new Position(startX, startY);
        }

        public void moveUp() {
            position.setY(position.getY() - 1);
        }

        public void moveDown(){
            position.setY(position.getY() + 1);
        }

        public void draw(TextGraphics graphics) {
            char representation = '|';
            graphics.putString(position.getX(), position.getY(), String.valueOf(representation));
        }

        public Position getPosition() {
            return position;
        }
        public void setPosition(Position position) {
            this.position = position;
        }

    }
