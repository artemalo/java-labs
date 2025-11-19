package sfedu.ictis.commands;

import sfedu.ictis.Command;

public class LengthCommand implements Command {

    @Override
    public void execute(String[] args) {
        int length;
        boolean useUppercase = true;
        boolean useLowercase = true;
        boolean useDigits = true;
        boolean useSpaces = false;
        boolean useSeparators = true;
        boolean useSpecsymobl = false;
    }

    @Override
    public String getUsage() {
        return "--length <size>";
    }

    @Override
    public String getDescription() {
        return "where <size> is length password";
    }
}
