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
            case "4" -> {
                String input = readLine(Messages.get("brackets.input.brackets"));
                System.out.println(Messages.get("brackets.input.description", input));
                BracketsValidator.Result validationResult = new BracketsValidator().apply(input);
                if (validationResult.isValid()) {
                    System.out.println(Messages.get("brackets.validation.success"));
                } else {
                    String suggestionMessage = switch (validationResult.errorType()) {
                        case MISSING_CLOSE_BRACKET -> Messages.get("brackets.validation.error.missing",
                                validationResult.openBracket(),
                                validationResult.openBracketIndex() + 1,
                                validationResult.suggestedCloseBracket());
                        case REDUNDANT_CLOSE_BRACKET -> Messages.get("brackets.validation.error.redundant",
                                validationResult.closeBracket(),
                                validationResult.closeBracketIndex() + 1);
                        case INVALID_CLOSE_BRACKET -> Messages.get("brackets.validation.error.invalid",
                                validationResult.closeBracket(),
                                validationResult.closeBracketIndex() + 1,
                                validationResult.openBracket(),
                                validationResult.openBracketIndex() + 1,
                                validationResult.suggestedCloseBracket());
                    };
                    System.out.println(suggestionMessage);
                }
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
