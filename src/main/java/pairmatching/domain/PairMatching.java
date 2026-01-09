package pairmatching.domain;

import java.util.List;
import pairmatching.message.user.DomainErrorMessage;

public class PairMatching {

    private static final int PAIR_COUNT = 2;
    private static final int MAX_TRY_COUNT = 3;
    private static final int REST_ZERO = 0;
    private static final int ODD_LAST_THREE = 3;
    private static final String DELIMITER = " : ";


    private List<Crew> crews;
    private final GeneratorShuffle generatorShuffle;
    private StringBuilder sb;

    private PairMatching(List<Crew> crews, GeneratorShuffle generatorShuffle) {
        this.crews = List.copyOf(crews);
        this.generatorShuffle = generatorShuffle;
    }

    public static PairMatching of(List<Crew> crews, GeneratorShuffle generatorShuffle) {
        return new PairMatching(crews, generatorShuffle);
    }

    public void start(String level) {
        int size = crews.size();
        if (size % PAIR_COUNT == REST_ZERO) {
            startEvenPairMatching(level);
            return;
        }
        startOddPairMatching(level);
    }

    private void startOddPairMatching(String level) {
        int tryCount = 0;
        while (true) {
            sb  = new StringBuilder();

            if (tryCount > MAX_TRY_COUNT) {
                throw new RuntimeException(DomainErrorMessage.FAILED_PAIR_MATCHING.getMessage());
            }

            this.crews = getShuffle();
            int size = crews.size() - ODD_LAST_THREE;
            if (isFailedStartPairMatching(level, size) || isFailedOddPairMatching(level, size)) {
                tryCount++;
                continue;
            }

            break;
        }
    }

    private boolean isFailedOddPairMatching(String level, int size) {
        for (int i = size; i < crews.size(); i++) {
            String crewFirstName = crews.get(i).getName();

            int endIndex = i + 1;
            if (endIndex == crews.size()) {
                endIndex = size;
            }

            String crewSecondName = crews.get(endIndex).getName();

            if (crews.get(i).isMatchingCrew(level, crewSecondName)) return true;
            if (crews.get(endIndex).isMatchingCrew(level, crewFirstName)) return true;

            if (size + 1 == crews.size()) {
                sb.append(crewFirstName).append(System.lineSeparator());
                continue;
            }
            sb.append(crewFirstName).append(DELIMITER);
        }
        return false;
    }

    private void startEvenPairMatching(String level) {
        int tryCount = 0;
        while (true) {
            sb  = new StringBuilder();

            if (tryCount > MAX_TRY_COUNT) {
                throw new RuntimeException(DomainErrorMessage.FAILED_PAIR_MATCHING.getMessage());
            }

            this.crews = getShuffle();
            if (isFailedStartPairMatching(level, crews.size())) {
                tryCount++;
                continue;
            }
            break;
        }
    }

    private List<Crew> getShuffle() {
        return generatorShuffle.shuffle(crews);
    }

    private boolean isFailedStartPairMatching(String level, int size) {
        for (int i = 0; i < size; i += PAIR_COUNT) {
            int endIndex = Math.min(i + PAIR_COUNT - 1, size);

            String crewFirstName = crews.get(i).getName();
            String crewSecondName = crews.get(endIndex).getName();
            sb.append(String.join(DELIMITER, crewFirstName, crewSecondName)).append(System.lineSeparator());
            if (crews.get(i).isMatchingCrew(level, crewSecondName)) return true;
            if (crews.get(endIndex).isMatchingCrew(level, crewFirstName)) return true;
        }
        return false;
    }

    public String getResultPairMatching() {
        return sb.toString();
    }
}
