package org.example;

import com.googlecode.lanterna.TextCharacter;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.screen.Screen;

public class MonsterZ extends Monster{
    Position position;

    public MonsterZ(Position position){
        super(position);
    }

    public void draw(TextGraphics graphics){
        graphics.putString(position.getX(), position.getY(), String.valueOf('Z'));;
    }
}
