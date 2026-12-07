package org.example.lab_04.handlers;

import org.example.lab_04.command.Command;
import org.example.lab_04.engine.GameCond;

public interface IHandlerCommand {
    void execute(Command command, GameCond condition);
}
