package sfedu.ictis.passwordGenerator.commands;

import sfedu.ictis.passwordGenerator.Command;
import sfedu.ictis.passwordGenerator.PasswordContext;

public class UppercaseCommand implements Command {
    private static final String UPPERCASE = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";

    @Override
    public void execute(PasswordContext context) {

    }

    @Override
    public String get() {
        return "upercase";
    }

    @Override
    public String getDescription() {
        return "include uppercase Latin letters: " + UPPERCASE;
    }
}
