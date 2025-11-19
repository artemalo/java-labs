package sfedu.ictis;

public interface Command {
    void execute(String[] args);
    String getUsage();
    String getDescription();
}
