package org.example.lab_04.buildings;

import org.example.lab_04.engine.GameObject;

public abstract class Building extends GameObject {
    public Building(String id, int x, int y, int health) {
        super(id, x, y, health);
    }
}
