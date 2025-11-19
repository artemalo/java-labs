package sfedu.ictis.passwordGenerator.commands;

import sfedu.ictis.passwordGenerator.Command;
import sfedu.ictis.passwordGenerator.PasswordContext;

public class SpecsymbolCommand implements Command {
    public static final String SPECSYMBOL = "~!@#$%^&*()+";

    @Override
    public void execute(PasswordContext context) {
        context.setUseSpecsymobl(true);
    }

    @Override
    public String get() {
        return "specsymbol";
    }

    @Override
    public String getDescription() {
        return "include special characters: " + SPECSYMBOL;
    }
}
