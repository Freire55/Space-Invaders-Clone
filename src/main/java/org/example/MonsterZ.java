package org.example;

import com.googlecode.lanterna.TextCharacter;
import com.googlecode.lanterna.screen.Screen;

public class MonsterZ extends Monster{
    Position position;

    public MonsterZ(Position position){
        super(position);
    }

    public void draw(Screen screen){
        screen.setCharacter(position.getX(), position.getY(), TextCharacter.fromCharacter('Z')[0]);
    }
}
