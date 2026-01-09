package pairmatching.message;

import java.text.DecimalFormat;

public interface Message {

    DecimalFormat df = new DecimalFormat("###,###원");

    String NEWLINE = System.lineSeparator();

    String getMessage();

    default String appendNewLineToMessage() {
        return getMessage() + NEWLINE;
    }

    default String prependNewLineToMessage() {
        return NEWLINE + getMessage();
    }

    default String format(Object... args) {
        return String.format(getMessage(), args);
    }

    default String decimalFormat(String s) {
        return df.format(s);
    }
}
