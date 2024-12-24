package org.example.viewer.game;

import org.example.model.Monster;
import org.example.model.MonsterX;
import org.example.model.MonsterY;
import org.example.model.MonsterZ;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.TerminalPosition;

public class MonsterViewer {

    public void draw(Monster monster, TextGraphics graphics) {
        if (monster == null) {
            throw new NullPointerException("Monster cannot be null");
        }
        if (graphics == null) {
            throw new NullPointerException("Graphics cannot be null");
        }

        String representation = " ";
        String color = " ";

        if (monster instanceof MonsterX) {
            representation = "X";
            color = "#FF4500";
        } else if (monster instanceof MonsterY) {
            representation = "Y";
            color = "#32CD32";
        } else if (monster instanceof MonsterZ) {
            representation = "Z";
            color = "#1E90FF";
        }

        graphics.setForegroundColor(TextColor.Factory.fromString(color));
        graphics.putString(new TerminalPosition(monster.getPosition().getX(), monster.getPosition().getY()), representation);
    }
}
