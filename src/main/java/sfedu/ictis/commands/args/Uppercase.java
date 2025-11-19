package sfedu.ictis.commands.args;

import sfedu.ictis.commands.Arg;

public class Uppercase implements Arg {
    private static final String UPPERCASE = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";

    @Override
    public void execute(String[] args) {

    }

    @Override
    public String getUsage() {
        return "--upercase,-uc";
    }

    @Override
    public String getDescription() {
        return "include uppercase Latin letters: " + UPPERCASE;
    }
}
