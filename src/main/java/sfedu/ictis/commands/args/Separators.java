package sfedu.ictis.commands.args;

import sfedu.ictis.commands.Arg;

public class Separators implements Arg {
    private static final String SEPARATORS = "-_";

    @Override
    public void execute(String[] args) {

    }

    @Override
    public String getUsage() {
        return "--separators,-sep";
    }

    @Override
    public String getDescription() {
        return "include separators: " + SEPARATORS;
    }
}
