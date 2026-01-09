package pairmatching.domain;

import java.util.List;
import pairmatching.message.user.DomainErrorMessage;

public class PairMatching {

    public static final int PAIR_COUNT = 2;
    public static final int MAX_TRY_COUNT = 3;
    public static final int REST_ZERO = 0;
    public static final int ODD_LAST_THREE = 3;

    private List<Crew> crews;
    private final GeneratorShuffle generatorShuffle;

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
            int endIndex = i + 1;
            if (endIndex == crews.size()) endIndex = size;

            if (crews.get(i).isMatchingCrew(level, crews.get(endIndex).getName())) {
                return true;
            }
            if (crews.get(endIndex).isMatchingCrew(level, crews.get(i).getName()))
                return true;
        }
        return false;
    }

    private void startEvenPairMatching(String level) {
        int tryCount = 0;
        while (true) {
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

            if (crews.get(i).isMatchingCrew(level, crews.get(endIndex).getName())) return true;
            if (crews.get(endIndex).isMatchingCrew(level, crews.get(i).getName())) return true;
        }
        return false;
    }
}
