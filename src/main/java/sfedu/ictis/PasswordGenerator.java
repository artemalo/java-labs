package sfedu.ictis;

import org.apache.commons.lang3.RandomStringUtils;

import java.util.Arrays;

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
            if (args.length == 0 || Arrays.asList(args).contains("-h") || Arrays.asList(args).contains("--help")) {
                help();
                return;
            }
            RandomStringUtils randomStringUtils;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }

    private static void help() {
        System.out.println("Usage: java -jar passwordgen.jar [option] [args...]");
        System.out.println();
        System.out.println("Options:");

        System.out.println();
        System.out.println("Args:");

    }
}
