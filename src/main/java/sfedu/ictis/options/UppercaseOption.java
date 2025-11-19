package sfedu.ictis.options;

import sfedu.ictis.Option;

public class UppercaseOption implements Option {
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
