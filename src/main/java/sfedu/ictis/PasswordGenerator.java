package sfedu.ictis;

import org.apache.commons.lang3.RandomStringUtils;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class PasswordGenerator {

    public static void main(String[] args) {
        int length = 10;
        boolean useUppercase = true;
        boolean useLowercase = true;
        boolean useDigits = true;
        boolean useSpaces = false;
        boolean useSeparators = true;
        boolean useSpecsymobl = false;

        try {
            /*if (args.length == 0 || Arrays.asList(args).contains("-h") || Arrays.asList(args).contains("--help")) {
                help();
                return;
            }*/
            Map<String, String> options = parseArgs(args);

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    private static Map<String, String> parseArgs(String[] args) {
        Map<String, String> options = new HashMap<>();

        for (int i = 0; i < args.length; i++) {
            String arg = args[i];

            if (arg.equals("--help") || arg.equals("-h")) {
                options.put("help", "");
                break;
            } else if (arg.startsWith("--")) {
                String key = arg.substring(2);
                if (i + 1 < args.length && !args[i + 1].startsWith("--")) {
                    options.put(key, args[i + 1]);
                    i++;
                } else {
                    options.put(key, "");
                }
            }
        }

        return options;
    }

    private static void help() {
        System.out.println("Usage: java -jar passwordgen.jar [options...]");
        System.out.println();
        System.out.println("Options:");

    }
}
