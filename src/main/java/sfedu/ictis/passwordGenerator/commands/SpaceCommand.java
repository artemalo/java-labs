package sfedu.ictis.passwordGenerator.commands;

import sfedu.ictis.passwordGenerator.Command;
import sfedu.ictis.passwordGenerator.PasswordContext;

public class SpaceCommand implements Command {
    public static final char SPACE = ' ';

    @Override
    public void execute(PasswordContext context) {
        context.setUseSpaces(true);
    }

    @Override
    public String get() {
        return "spaces";
    }

    @Override
    public String getDescription() {
        return "include Space: '" + SPACE + "'";
    }
}
