package pairmatching.message.user;

import pairmatching.message.Message;

public enum InputMessage implements Message {

    SELECT_NOTICE(String.join(System.lineSeparator(), "과정, 레벨, 미션을 선택하세요.", "ex) 백엔드, 레벨1, 자동차경주"));

    private final String message;

    InputMessage(String message) {this.message = message;}

    @Override
    public String getMessage() {return message;}
}
