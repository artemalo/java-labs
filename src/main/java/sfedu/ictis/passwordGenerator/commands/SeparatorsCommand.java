package sfedu.ictis.passwordGenerator.commands;

import sfedu.ictis.passwordGenerator.Command;
import sfedu.ictis.passwordGenerator.PasswordContext;

public class SeparatorsCommand implements Command {
    private static final String SEPARATORS = "-_";

    @Override
    public void execute(PasswordContext context) {

    }

    @Override
    public String get() {
        return "separators";
    }

    @Override
    public String getDescription() {
        return "include separators: " + SEPARATORS;
    }
}
