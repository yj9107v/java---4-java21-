package pairmatching.message.user;

import pairmatching.message.Message;

public enum DomainErrorMessage implements Message {

    NOT_INVALID_INPUT("[ERROR] 유효하지 않은 입력 값입니다. 다시 입력해 주세요."),
    NOT_CONTAIN_MISSION("[ERROR] 레벨에 없는 미션입니다. 다시 입력해 주세요."),
    FAILED_PAIR_MATCHING("[ERROR] 페어매칭에 실패했습니다.");

    private final String message;

    DomainErrorMessage(String message) {
        this.message = message;
    }

    @Override
    public String getMessage() {
        return message;
    }
}
