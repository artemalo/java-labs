package sfedu.ictis.passwordGenerator.commands;

import sfedu.ictis.passwordGenerator.Command;
import sfedu.ictis.passwordGenerator.PasswordContext;

public class NoLowercaseCommand implements Command {
    @Override
    public void execute(PasswordContext context) {
        context.setUseLowercase(false);
    }

    @Override
    public String get() {
        return "no-lowercase";
    }

    @Override
    public String getDescription() {
        return "uninclude lowercase Latin letters";
    }
}
