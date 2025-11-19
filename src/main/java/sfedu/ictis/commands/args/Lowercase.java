package sfedu.ictis.commands.args;

import sfedu.ictis.commands.Arg;

public class Lowercase implements Arg {
    private static final String LOWERCASE = "abcdefghijklmnopqrstuvwxyz";

    @Override
    public void execute(String[] args) {

    }

    @Override
    public String getUsage() {
        return "--lowercase,-lc";
    }

    @Override
    public String getDescription() {
        return "include lowercase Latin letters: " + LOWERCASE;
    }
}
