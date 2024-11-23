package org.example;

import com.googlecode.lanterna.TextCharacter;
import com.googlecode.lanterna.screen.Screen;

public class MonsterS extends Monster{
    Position position;

    public MonsterS(Position position){
        super(position);
    }

    public void draw(Screen screen){
        screen.setCharacter(position.getX(), position.getY(), TextCharacter.fromCharacter('S')[0]);
    }
}
