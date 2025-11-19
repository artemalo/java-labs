package sfedu.ictis.options;

import sfedu.ictis.Option;

public class LowercaseOption implements Option {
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
