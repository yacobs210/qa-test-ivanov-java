package by.nikita;

import java.util.List;
import java.util.Scanner;

public class App {

    private static final Scanner INPUT = new Scanner(System.in);

    public static void main(String[] args) {
        boolean keepRunning = true;
        while (keepRunning) {
            printOptions();
            try {
                String option = readLine(Messages.get("options.choose"));
                keepRunning = handleOption(option.trim().toLowerCase());
            } catch (Exception e) {
                System.out.println(" ! " + e.getLocalizedMessage());
            }
            if (keepRunning) {
                System.out.println(Messages.get("options.back.to.list"));
            }
        }
        System.out.println(Messages.get("options.finished"));
    }

    private static void printOptions() {
        System.out.println(Messages.get("options.list"));
    }

    /**
     * @return false when option is to exit
     */
    private static boolean handleOption(String option) {
        return switch (option) {
            case "1" -> {
                Algorithms.runCompareInputToNumber(readLine(Messages.get("numbers.input.integer")), 7);
                yield true;
            }
            case "2" -> {
                Algorithms.runFindName(readLine(Messages.get("names.input.name")), List.of("John"));
                yield true;
            }
            case "3" -> {
                Algorithms.runFilterNumbersThatAreMultiples(readLine(Messages.get("array.input.array")), 3);
                yield true;
            }
            case "0" -> false;
            default -> {
                System.out.println(Messages.get("options.unknown", option));
                yield true;
            }
        };
    }

    private static String readLine(String prompt) {
        System.out.print(prompt + ": ");
        if (!INPUT.hasNextLine()) {
            throw new IllegalStateException("Input stream has reached the end");
        }
        return INPUT.nextLine();
    }
}
