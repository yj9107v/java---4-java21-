package pairmatching.domain;

import java.util.List;
import pairmatching.message.user.DomainErrorMessage;

public enum Level {

    LEVEL1("레벨1", List.of("자동차경주", "로또", "숫자야구게임")),
    LEVEL2("레벨2", List.of("장바구니", "결제", "지하철노선도")),
    LEVEL3("레벨3", null),
    LEVEL4("레벨4", List.of("성능개선", "배포")),
    LEVEL5("레벨5", null);

    private final String name;
    private final List<String> mission;

    Level(String name, List<String> mission) {
        this.name = name;
        this.mission = mission;
    }

    public static void findMission(String level, String mission) {
        if (LEVEL1.name.equals(level) && LEVEL1.mission.contains(mission)) return;
        if (LEVEL2.name.equals(level) && LEVEL2.mission.contains(mission)) return;
        if (LEVEL3.name.equals(level) && LEVEL3.mission.contains(mission)) return;
        if (LEVEL4.name.equals(level) && LEVEL4.mission.contains(mission)) return;
        if (LEVEL5.name.equals(level) && LEVEL5.mission.contains(mission)) return;

        throw new IllegalArgumentException(DomainErrorMessage.NOT_CONTAIN_MISSION.getMessage());
    }

    public static Level findLevel(String level) {
        if (LEVEL1.name.equals(level)) return LEVEL1;
        if (LEVEL2.name.equals(level)) return LEVEL2;
        if (LEVEL3.name.equals(level)) return LEVEL3;
        if (LEVEL4.name.equals(level)) return LEVEL4;
        return LEVEL5;

    }
}
