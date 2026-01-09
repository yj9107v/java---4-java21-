package pairmatching.infra;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.List;
import pairmatching.domain.Crew;
import pairmatching.domain.GeneratorShuffle;

public class MissionUtilsRandoms implements GeneratorShuffle {
    @Override
    public List<Crew> shuffle(List<Crew> crews) {
        return Randoms.shuffle(crews);
    }
}
