package command;

import java.util.ArrayList;
import java.util.List;

public class CustomizationHistory {

    private List<Command> history;

    public CustomizationHistory() {
        this.history = new ArrayList<>();
    }

    public void run(Command command) {
        if (command == null) {
            throw new IllegalArgumentException("Command cannot be empty.");
        }
        command.execute();
        history.add(command);
    }

    public void undoLast() {
        if (history.isEmpty()) {
            System.out.println("Nothing to undo.");
            return;
        }
        Command last = history.remove(history.size() - 1);
        last.undo();
    }

    public void clear() {
        history.clear();
    }

    public int getSize() {
        return history.size();
    }
}