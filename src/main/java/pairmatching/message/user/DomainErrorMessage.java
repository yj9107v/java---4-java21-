package pairmatching.message.user;

import pairmatching.message.Message;

public enum DomainErrorMessage implements Message {

    NOT_INVALID_INPUT("[ERROR] 유효하지 않은 입력 값입니다. 다시 입력해 주세요.");

    private final String message;

    DomainErrorMessage(String message) {
        this.message = message;
    }

    @Override
    public String getMessage() {
        return message;
    }
}
