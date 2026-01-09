package pairmatching.message.developer;

import pairmatching.message.Message;

public enum DeveloperErrorMessage implements Message {

    CANNOT_INSTANCE_CLASS("[ERROR] %s 클래스는 인스턴스화 할 수 없습니다."),
    NULL_VALUE("[ERROR] 값이 null입니다.");

    private final String message;

    DeveloperErrorMessage(String message) {
        this.message = message;
    }

    @Override
    public String getMessage() {
        return message;
    }
}
