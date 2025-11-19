package sfedu.ictis.passwordGenerator.commands;

import sfedu.ictis.passwordGenerator.Command;
import sfedu.ictis.passwordGenerator.PasswordContext;

public record LengthCommand(int length) implements Command {

    @Override
    public void execute(PasswordContext context) {
        context.setLength(length);
    }

    @Override
    public String get() {
        return "length <size>";
    }

    @Override
    public String getDescription() {
        return "where <size> is length password";
    }
}
