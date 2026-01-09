package pairmatching.message.user;

import pairmatching.message.Message;

public enum OutputMessage implements Message {

    SELECT_FUNCTION_NOTICE(
            String.join(System.lineSeparator(), "기능을 선택하세요.", "1. 페어 매칭", "2. 페어 조회", "3. 페어 초기화", "Q. 종료")),
    DIVIDING_LINE("#############################################"),
    PROCESS_AND_MISSION_INFO(String.join(System.lineSeparator(),
            DIVIDING_LINE.getMessage(),
            "과정: 백엔드 | 프론트엔드",
            "미션:",
            "  - 레벨1: 자동차경주 | 로또 | 숫자야구게임",
            "  - 레벨2: 장바구니 | 결제 | 지하철노선도",
            "  - 레벨3: ",
            "  - 레벨4: 성능개선 | 배포", "  - 레벨5: ",
            DIVIDING_LINE.getMessage())),
    REMATCHING_NOTICE("페어 재매칭을 시도하겠습니까?"),
    RESULT_PAIR_MATCHING_NOTICE("페어 매칭 결과입니다.");

    private final String message;

    OutputMessage(String message) {this.message = message;}

    @Override
    public String getMessage() {return message;}
}
