package sfedu.ictis.commands.args;

import sfedu.ictis.commands.Arg;

public class Digits implements Arg {
    private static final String DIGITS = "0123456789";

    @Override
    public void execute(String[] args) {

    }

    @Override
    public String getUsage() {
        return "--digits,-d";
    }

    @Override
    public String getDescription() {
        return "include numbers: " + DIGITS;
    }
}
