package sfedu.ictis;

public interface Option {
    void execute(String[] args);
    String getUsage();
    String getDescription();
}
