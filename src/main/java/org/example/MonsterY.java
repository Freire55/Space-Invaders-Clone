package org.example;

import com.googlecode.lanterna.TextCharacter;
import com.googlecode.lanterna.screen.Screen;

public class MonsterY extends Monster{
    Position position;

    public MonsterY(Position position){
        super(position);
    }

    public void draw(Screen screen){
        screen.setCharacter(position.getX(), position.getY(), TextCharacter.fromCharacter('Y')[0]);
    }
}
