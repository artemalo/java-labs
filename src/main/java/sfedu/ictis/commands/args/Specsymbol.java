package sfedu.ictis.commands.args;

import sfedu.ictis.commands.Arg;

public class Specsymbol implements Arg {
    private static final String SPECSYMBOL = "~!@#$%^&*()+";

    @Override
    public void execute(String[] args) {

    }

    @Override
    public String getUsage() {
        return "--specsymbol,-S";
    }

    @Override
    public String getDescription() {
        return "include special characters: " + SPECSYMBOL;
    }
}
