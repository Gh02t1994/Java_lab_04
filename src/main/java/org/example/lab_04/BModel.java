package org.example.lab_04;

import org.example.lab_04.script.GameScript;

public class BModel {
    static Model m = new Model(new GameScript());

    public static Model build() {
        return m;
    }
}
