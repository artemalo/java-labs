package sfedu.ictis.options;

import sfedu.ictis.Option;

public class SpecsymbolOption implements Option {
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
