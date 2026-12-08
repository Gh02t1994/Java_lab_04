package org.example.lab_04;

import org.example.lab_04.command.Command;
import org.example.lab_04.command.Parser;
import org.example.lab_04.engine.GameCond;
import org.example.lab_04.script.GameScript;
import org.example.lab_04.engine.GameEngine;
import org.example.lab_04.subsribers.ConsoleLog;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

public class Model implements Iterable<Command> {

    private GameScript gameScript;
    private final Parser parser = new Parser();
    private GameEngine engine;
    private int currentIndex = 0;

    private ArrayList<IObserver> allObservers = new ArrayList<>();

    public Model(GameScript gameScript) {
        this.gameScript = gameScript;
        newGame();
    }

    private void newGame() {
        engine = new GameEngine();
        engine.getCondition().getEventManager().subscribe(new ConsoleLog());
        currentIndex = 0;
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

    public void addObserver(IObserver observer) {
        allObservers.add(observer);
        refresh();
    }

    public void nextStep() throws Exception {
        if (currentIndex >= gameScript.size()) {
            throw new Exception("Все команды выполнены");
        }

        Command command = gameScript.get(currentIndex);
        currentIndex++;
        engine.exec(command);
        refresh();
    }

    public void resetGame() {
        gameScript.clear();
        newGame();
        refresh();
    }

    public GameCond getCondition() {
        return engine.getCondition();
    }

    public int getCurrentIndex() {
        return currentIndex;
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
