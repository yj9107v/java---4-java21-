package pairmatching.message.user;

import pairmatching.message.Message;

public enum OutputMessage implements Message {

    SELECT_FUNCTION_NOTICE(
            String.join(System.lineSeparator(), "기능을 선택하세요.", "1. 페어 매칭", "2. 페어 조회", "3. 페어 초기화", "Q. 종료"));

    private final String message;

    OutputMessage(String message) {this.message = message;}

    @Override
    public String getMessage() {return message;}
}
