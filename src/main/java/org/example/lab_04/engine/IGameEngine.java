package org.example.lab_04.engine;

import org.example.lab_04.command.Command;

public interface IGameEngine {
    void exec(Command command);
}
