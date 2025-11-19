package sfedu.ictis.passwordGenerator.commands;

import sfedu.ictis.passwordGenerator.Command;
import sfedu.ictis.passwordGenerator.PasswordContext;

public class LowercaseCommand implements Command {
    private static final String LOWERCASE = "abcdefghijklmnopqrstuvwxyz";

    @Override
    public void execute(PasswordContext context) {

    }

    @Override
    public String get() {
        return "lowercase";
    }

    @Override
    public String getDescription() {
        return "include lowercase Latin letters: " + LOWERCASE;
    }
}
