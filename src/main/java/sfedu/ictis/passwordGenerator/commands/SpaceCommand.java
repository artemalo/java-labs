package sfedu.ictis.passwordGenerator.commands;

import sfedu.ictis.passwordGenerator.Command;
import sfedu.ictis.passwordGenerator.PasswordContext;

public class SpaceCommand implements Command {
    private static final char SPACE = ' ';

    @Override
    public void execute(PasswordContext context) {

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
