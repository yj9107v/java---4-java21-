package pairmatching.domain;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public class Crew {

    private final Course course;
    private final String name;
    private final Map<Level, List<String>> recordPairMatching = new EnumMap<>(Level.class);

    private Crew(Course course, String name) {
        this.course = course;
        this.name = name;

        for (Level level : Level.values()) {
            recordPairMatching.put(level, new ArrayList<>());
        }
    }

    public static Crew of(Course course, String name) {
        return new Crew(course, name);
    }

    public boolean isMatchingCrew(String level, String otherCrew) {
        Level l = Level.findLevel(level);

        if (recordPairMatching.get(l).contains(otherCrew)) {
            return true;
        }

        recordPairMatching.get(l).add(otherCrew);
        return false;
    }

    public String getName() {
        return name;
    }
}
