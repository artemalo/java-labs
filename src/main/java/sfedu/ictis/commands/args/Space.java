package sfedu.ictis.commands.args;

import sfedu.ictis.commands.Arg;

public class Space implements Arg {
    private static final char SPACE = ' ';

    @Override
    public void execute(String[] args) {

    }

    @Override
    public String getUsage() {
        return "--spaces,-sp";
    }

    @Override
    public String getDescription() {
        return "include Space: '" + SPACE + "'";
    }
}
