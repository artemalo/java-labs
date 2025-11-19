package sfedu.ictis.options;

import sfedu.ictis.Option;

public class SpaceOption implements Option {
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
