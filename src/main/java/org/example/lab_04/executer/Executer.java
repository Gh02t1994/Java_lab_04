package org.example.lab_04.executer;

import org.example.lab_04.command.Command;
import org.example.lab_04.engine.IGameEngine;
import org.example.lab_04.script.GameScript;

public class Executer {
    private IGameEngine engine;

    public Executer(IGameEngine engine) {
        this.engine = engine;
    }

    public void run(GameScript script) {
        for (Command command : script) {
            try {
                engine.exec(command);
            } catch (Exception e) {
                System.out.println("Ошибка: " + e.getMessage());
            }
        }
    }
}
