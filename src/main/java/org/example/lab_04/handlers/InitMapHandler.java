package org.example.lab_04.handlers;

import org.example.lab_04.engine.Map;
import org.example.lab_04.command.Command;
import org.example.lab_04.engine.GameCond;

public class InitMapHandler implements IHandlerCommand {
    @Override
    public void execute(Command command, GameCond condition) {
        String[] arguments = command.getArguments();

        int x = Integer.parseInt(arguments[0]);
        int y = Integer.parseInt(arguments[1]);

        if (x < 1 || y < 1) {
            throw new IllegalArgumentException("Размер карты не может быть отрицательным");
        }

        if (condition.getMap() != null) {
            throw new IllegalStateException("Карта уже создана");
        }

        Map map = new Map(x, y);
        condition.setMap(map);

        System.out.println("Карта успешно создана");
    }
}
