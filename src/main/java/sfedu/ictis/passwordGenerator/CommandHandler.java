package sfedu.ictis.passwordGenerator;

import java.util.*;

public class CommandHandler {
    private final List<Command> commands = new ArrayList<>();

    public void addCommand(Command command) {
        commands.add(command);
    }

    public void executeAll(PasswordContext context) throws Exception {
        for (Command command : commands) {
            command.execute(context);
        }
    }
}
