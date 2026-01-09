package pairmatching.parser;

import java.util.List;
import pairmatching.message.developer.DeveloperErrorMessage;
import pairmatching.message.user.DomainErrorMessage;
import pairmatching.message.user.ParserErrorMessage;

public final class InputParser {

    private static final String DELIMITER_COMMA = ", ";
    private static final String DELIMITER_HYPHEN = "-";
    private static final String STRICT_NUMERIC_PATTERN = "[1-9]\\d*";

    private InputParser() {
        throw new AssertionError(DeveloperErrorMessage.CANNOT_INSTANCE_CLASS.format(InputParser.class.getName()));
    }

    public static List<Integer> parseDelimitedToIntegersStrict(String input) {
        return splitByDelimiterStrict(input).stream()
                .map(InputParser::parseIntStrict)
                .toList();
    }

    public static List<String> splitByDelimiterStrict(String input) {
        validateBlank(input);
        return List.of(input.trim().split(DELIMITER_COMMA));
    }

    public static int parseIntStrict(String input) {
        validateBlank(input);
        validateNumericStrict(input);
        validateIntegerRange(input);

        return Integer.parseInt(input);
    }

    private static void validateBlank(String input) {
        if (input == null || input.isBlank()) {
            throw new IllegalArgumentException(DomainErrorMessage.NOT_INVALID_INPUT.getMessage());
        }
    }

    private static void validateNumericStrict(String input) {
        if (!input.matches(STRICT_NUMERIC_PATTERN)) {
            throw new IllegalArgumentException(DomainErrorMessage.NOT_INVALID_INPUT.getMessage());
        }
    }

    private static void validateIntegerRange(String input) {
        try {
            Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(DomainErrorMessage.NOT_INVALID_INPUT.getMessage());
        }
    }
}
