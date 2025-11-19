package sfedu.ictis.passwordGenerator.commands;

import sfedu.ictis.passwordGenerator.Command;
import sfedu.ictis.passwordGenerator.PasswordContext;

public class DigitsCommand implements Command {
    private static final String DIGITS = "0123456789";

    @Override
    public void execute(PasswordContext context) {

    }

    @Override
    public String get() {
        return "digits";
    }

    @Override
    public String getDescription() {
        return "include numbers: " + DIGITS;
    }
}
