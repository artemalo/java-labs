package sfedu.ictis.passwordGenerator.commands;

import sfedu.ictis.passwordGenerator.Command;
import sfedu.ictis.passwordGenerator.PasswordContext;

public record LengthCommand(int length) implements Command {

    @Override
    public void execute(PasswordContext context) {
        if (!(length > 0 && length < 100))
            throw new RuntimeException("This <size>:" + length + " isn't in 0 < size < 100");
        context.setLength(length);
    }

    @Override
    public String get() {
        return "length";
    }

    @Override
    public String getDescription() {
        return "where <size> is length password";
    }
}
