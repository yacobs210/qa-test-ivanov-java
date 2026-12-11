package by.nikita;

import java.util.*;

public class Algorithms {

    /**
     * Algorithm 1.
     */
    public static void runCompareInputToNumber(String input, int numberForComparison) {
        if (input.isBlank()) {
            System.out.println(Messages.get("input.blank", input));
            return;
        }
        try {
            int number = Integer.parseInt(input);
            System.out.println(Messages.get("numbers.input.entered", number));
            if (number > numberForComparison) {
                System.out.println(Messages.get("numbers.is.greater", numberForComparison));
            } else {
                System.out.println(Messages.get("numbers.is.less", numberForComparison));
            }
        } catch (NumberFormatException e) {
            System.out.println(Messages.get("numbers.input.error", input));
        }
    }

    /**
     * Algorithm 2.
     */
    public static void runFindName(String input, Collection<String> names) {
        if (input.isBlank()) {
            System.out.println(Messages.get("input.blank", input));
            return;
        }
        String searchQuery = input.trim().toUpperCase();
        Optional<String> searchResult = names.stream()
                .filter(name -> name.equalsIgnoreCase(searchQuery))
                .findFirst();
        if (searchResult.isEmpty()) {
            System.out.println(Messages.get("names.missing"));
            return;
        }
        System.out.println(Messages.get("names.hello", searchResult.get()));
    }

    /**
     * Algorithm 3.
     */
    public static void runFilterNumbersThatAreMultiples(String input, int multiplier) {
        if (input.isBlank()) {
            System.out.println(Messages.get("input.blank", input));
            return;
        }
        String[] inputElements = input.trim().split("\\s*,\\s*");
        Optional<String> nonNumericElement = Arrays.stream(inputElements)
                .filter(element -> !element.matches("\\+?[1-9]\\d*"))
                .findFirst();
        if (nonNumericElement.isPresent()) {
            System.out.println(Messages.get("array.input.error", Arrays.toString(inputElements), nonNumericElement.get()));
            return;
        }
        int[] numericArray = Arrays.stream(inputElements)
                .mapToInt(Integer::parseUnsignedInt)
                .toArray();
        int[] multiplesArray = Arrays.stream(numericArray)
                .filter(number -> number % multiplier == 0)
                .toArray();
        System.out.println((multiplesArray.length == 0)
                ?
                Messages.get("array.input.description.without",
                        numericArray.length,
                        Arrays.toString(numericArray),
                        multiplier)
                :
                Messages.get("array.input.description.with",
                        numericArray.length,
                        Arrays.toString(numericArray),
                        multiplesArray.length,
                        multiplier,
                        Arrays.toString(multiplesArray)));
    }
}
