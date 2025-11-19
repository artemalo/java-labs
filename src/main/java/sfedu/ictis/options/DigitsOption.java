package sfedu.ictis.options;

import sfedu.ictis.Option;

public class DigitsOption implements Option {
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
