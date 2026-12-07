package org.example.lab_04;

import org.example.lab_04.command.Command;
import org.example.lab_04.command.Parser;
import org.example.lab_04.script.GameScript;
import org.example.lab_04.engine.GameCond;
import org.example.lab_04.engine.GameEngine;
import org.example.lab_04.subsribers.ConsoleLog;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

public class Model implements Iterable<Command> {

    private GameScript gameScript;
    private final Parser parser = new Parser();

    private ArrayList<IObserver> allObservers = new ArrayList<>();

    public Model(GameScript gameScript) {
        this.gameScript = gameScript;
    }

    private void refresh() {
        allObservers.forEach(observer -> observer.event(this));
    }

    @Override
    public Iterator<Command> iterator() {
        return gameScript.iterator();
    }

    public void addCommand(String text) throws Exception {
        gameScript.add(parser.parse(text));
        refresh();
    }

    public void removeCommand(Command command) {
        gameScript.delete(command);
        refresh();
    }

    public void raiseCommand(Command command) {
        gameScript.raise_up(command);
        refresh();
    }

    public void lowerCommand(Command command) {
        gameScript.put_down(command);
        refresh();
    }

    // [НОВОЕ] сюда потом пишется логика выполнения очередной команды
    public void nextStep() {
        // TODO
        refresh();
    }

    // [НОВОЕ] сюда потом пишется логика сброса игры
    public void resetGame() {
        // TODO
        refresh();
    }

    public void addObserver(IObserver observer) {
        allObservers.add(observer);
        refresh();
    }

    public GameScript getGameScript() {
        return gameScript;
    }

    public String getMostPopular() {
        String popular = gameScript.mostPopularCommand();
        if (popular == null) {
            return "-";
        }
        return popular;
    }

    public String getCommandsStats() {
        String all = "";
        for (Map.Entry<String, Long> entry : gameScript.countAllCommands().entrySet()) {
            all += entry.getKey() + "   " + entry.getValue() + "\n";
        }
        return all;
    }

    public String getUnits() {
        return String.join(", ", gameScript.unigueUnitId());
    }

    public boolean hasAttack() {
        return gameScript.containsCommandType("attack");
    }
}
