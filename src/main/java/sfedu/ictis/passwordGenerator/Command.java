package sfedu.ictis.passwordGenerator;

public interface Command {
    void execute(PasswordContext context);
    String get();
    String getDescription();
}
