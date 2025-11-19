package sfedu.ictis.options;

import sfedu.ictis.Option;

public class SeparatorsOption implements Option {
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
