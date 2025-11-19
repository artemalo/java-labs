package sfedu.ictis.commands;

public interface Arg {
    void execute(String[] args);
    String getUsage();
    String getDescription();
}
