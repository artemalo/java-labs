package sfedu.ictis;

import sfedu.ictis.passwordGenerator.Command;
import sfedu.ictis.passwordGenerator.CommandHandler;
import sfedu.ictis.passwordGenerator.PasswordContext;
import sfedu.ictis.passwordGenerator.commands.*;

import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Main {
    static Map<String, Command> registry = Stream.of(
            new LengthCommand(0),
            new NoLowercaseCommand(),
            new LowercaseCommand(),
            new UppercaseCommand(),
            new DigitsCommand(),
            new SeparatorsCommand(),
            new SpaceCommand(),
            new SpecsymbolCommand()
    ).collect(Collectors.toMap(Command::get, cmd -> cmd));

    public static void main(String[] args) {
        try {
            PasswordContext context = new PasswordContext();
            CommandHandler handler = new CommandHandler();

            parseArgs(args, handler);

            handler.executeAll(context);

        } catch (Exception e) {
            System.out.println("Try: java -jar passwordgen.jar --help");
            throw new RuntimeException(e);
        }
    }

    private static void parseArgs(String[] args, CommandHandler handler) throws Exception {
        for (int i = 0; i < args.length; i++) {
            String arg = args[i];

            if (arg.equals("--help") || arg.equals("-h")) {
                printUsage();
                System.exit(0);
            } else if (arg.startsWith("--")) {
                String key = arg.substring(2);

                if (registry.containsKey(key)) {

                    if (i + 1 < args.length && !args[i + 1].startsWith("--")) {
                        Command cmd = registry.get(key);
                        if (cmd.getClass() == LengthCommand.class) {
                            /*try {
                                int length = Integer.parseInt(args[i + 1]);
                                registry.replace(key, new LengthCommand(length));
                            } catch (Exception e) {
                                throw new RuntimeException(e);
                            }?*/
                            int length = Integer.parseInt(args[i + 1]);
                            registry.replace(key, new LengthCommand(length));
                        } else
                            throw new RuntimeException("This command hasn't arg " + args[i + 1]);
                        i++;
                    }

                    handler.addCommand(registry.get(key));
                } else {
                    throw new RuntimeException("Registry hasn't a '" + key + "'");
                }
            }
        }
    }

    private static void printUsage() {
        System.out.println("Usage: java -jar passwordgen.jar [options...]");
        System.out.println();
        System.out.println("Options:");

    }
}
