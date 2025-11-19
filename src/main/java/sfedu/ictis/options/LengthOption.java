package sfedu.ictis.options;

import sfedu.ictis.Option;

public class LengthOption implements Option {

    @Override
    public void execute(String[] args) {

    }

    @Override
    public String getUsage() {
        return "--length <size>";
    }

    @Override
    public String getDescription() {
        return "where <size> is length password";
    }
}
