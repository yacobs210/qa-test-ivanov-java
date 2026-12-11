package by.nikita;

import java.util.Map;
import java.util.TreeMap;
import java.util.function.Function;

public class BracketsValidator implements Function<String, BracketsValidator.Result> {

    private final static Map<Character, Character> OPEN_CLOSE_BRACKETS = Map.of('(', ')', '{', '}', '[', ']');

    @Override
    public Result apply(String input) {
        TreeMap<Integer, Character> indexesOpenBrackets = new TreeMap<>();

        for (int index = 0; index < input.length(); index++) {
            char symbol = input.charAt(index);

            boolean isOpenBracket = OPEN_CLOSE_BRACKETS.containsKey(symbol);
            if (isOpenBracket) {
                indexesOpenBrackets.put(index, symbol);
            }

            boolean isCloseBracket = !isOpenBracket && OPEN_CLOSE_BRACKETS.containsValue(symbol);
            boolean isValidCloseBracket = isCloseBracket
                    && !indexesOpenBrackets.isEmpty()
                    && OPEN_CLOSE_BRACKETS.get(indexesOpenBrackets.lastEntry().getValue()).equals(symbol);
            if (isValidCloseBracket) {
                indexesOpenBrackets.pollLastEntry();
            }

            if (isCloseBracket && !isValidCloseBracket) {
                if (indexesOpenBrackets.isEmpty()) {
                    return Result.redundantCloseBracket(symbol, index);
                } else {
                    Map.Entry<Integer, Character> lastOpenBracket = indexesOpenBrackets.lastEntry();
                    return Result.invalidCloseBracket(lastOpenBracket.getValue(), lastOpenBracket.getKey(), symbol, index);
                }
            }
        }

        if (!indexesOpenBrackets.isEmpty()) {
            Map.Entry<Integer, Character> lastOpenBracket = indexesOpenBrackets.lastEntry();
            return Result.missingCloseBracket(lastOpenBracket.getValue(), lastOpenBracket.getKey());
        }

        return Result.success();
    }

    public enum ErrorType {
        MISSING_CLOSE_BRACKET, REDUNDANT_CLOSE_BRACKET, INVALID_CLOSE_BRACKET
    }

    public record Result(boolean isValid, ErrorType errorType, Character openBracket, Integer openBracketIndex,
                         Character closeBracket, Integer closeBracketIndex, Character suggestedCloseBracket) {

        public static Result success() {
            return new Result(true, null, null, null, null, null, null);
        }

        public static Result missingCloseBracket(char openBracket, int openBracketIndex) {
            return error(ErrorType.MISSING_CLOSE_BRACKET, openBracket, openBracketIndex, null, null);
        }

        public static Result redundantCloseBracket(char closeBracket, int closeBracketIndex) {
            return error(ErrorType.REDUNDANT_CLOSE_BRACKET, null, null, closeBracket, closeBracketIndex);
        }

        public static Result invalidCloseBracket(char openBracket, int openBracketIndex, char closeBracket, int closeBracketIndex) {
            return error(ErrorType.INVALID_CLOSE_BRACKET, openBracket, openBracketIndex, closeBracket, closeBracketIndex);
        }

        private static Result error(ErrorType type, Character openBracket, Integer openBracketIndex, Character closeBracket, Integer closeBracketIndex) {
            return new Result(false, type, openBracket, openBracketIndex, closeBracket, closeBracketIndex,
                    openBracket != null ? OPEN_CLOSE_BRACKETS.get(openBracket) : null);
        }
    }
}
