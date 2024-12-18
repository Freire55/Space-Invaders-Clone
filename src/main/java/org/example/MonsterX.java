package org.example;

import com.googlecode.lanterna.TextCharacter;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.screen.Screen;

public class MonsterX extends Monster{

    public MonsterX(Position position, int points){
        super(position, points);
    }

    public void draw(TextGraphics graphics){
        graphics.putString(position.getX(), position.getY(), String.valueOf('X'));;
    }
}
