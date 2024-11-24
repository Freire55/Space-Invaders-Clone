package org.example;

import com.googlecode.lanterna.TextCharacter;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.screen.Screen;

public class MonsterX extends Monster{

    public MonsterX(Position position){
        super(position);
    }

    public void draw(TextGraphics graphics){
        graphics.putString(position.getX(), position.getY(), String.valueOf('X'));;
    }

    public Bullet shoot() {
        return new Bullet(position.getX(), position.getY() + 1);  // Bullet starts below the monster
    }
}
