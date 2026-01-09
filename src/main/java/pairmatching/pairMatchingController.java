package pairmatching;

import static pairmatching.domain.policy.Policy.*;

import java.nio.file.Path;
import java.util.List;
import pairmatching.common.retry.RetryExecutor;
import pairmatching.domain.Course;
import pairmatching.domain.Crew;
import pairmatching.domain.Level;
import pairmatching.domain.PairMatching;
import pairmatching.infra.MissionUtilsRandoms;
import pairmatching.message.user.InputMessage;
import pairmatching.message.user.OutputMessage;
import pairmatching.parser.InputParser;
import pairmatching.view.FileReader;
import pairmatching.view.InputView;
import pairmatching.view.OutputView;

public class pairMatchingController {

    private final static int INDEX_FIRST = 1;

    private final InputView inputView;
    private final OutputView outputView;
    private final FileReader fileReader;

    public pairMatchingController(InputView inputView, OutputView outputView, FileReader fileReader) {
        this.inputView = inputView;
        this.outputView = outputView;
        this.fileReader = fileReader;
    }

    public void run() {
        RetryExecutor.retryUntilValid(() -> {
            outputView.print(OutputMessage.SELECT_FUNCTION_NOTICE.getMessage());

            String selectFunction = inputView.missionReadLine();

            if (isQuit(selectFunction)) {
                return 0;
            }

            findFunction(selectFunction);

            return 0;
        });
    }

    private boolean isQuit(String selectFunction) {
        return selectFunction.equals(QUIT);
    }

    private void findFunction(String selectFunction) {
        int selectFunctionNumber = InputParser.parseIntStrict(selectFunction);

        if (selectFunctionNumber == 1) {
            runPairMatchingFeature();
            return;
        }
        if (selectFunctionNumber == 2) {
            outputView.print(OutputMessage.PROCESS_AND_MISSION_INFO.prependNewLineToMessage());
            return;
        }
        if (selectFunctionNumber == 3) {
            return;
        }
    }

    private void runPairMatchingFeature() {
        outputView.print(OutputMessage.PROCESS_AND_MISSION_INFO.prependNewLineToMessage());

        RetryExecutor.retryUntilValid(() -> {
            String rawSelect = inputView.askUserInput(InputMessage.SELECT_NOTICE.getMessage());
            List<String> selectInfo = InputParser.splitByDelimiterStrict(rawSelect);
            String course = selectInfo.getFirst();
            String level = selectInfo.get(INDEX_FIRST);
            String mission = selectInfo.getLast();

            validateMissionContain(level, mission);

            List<String> courseCrews = selectCourseCrew(course);

            List<Crew> crews = courseCrews.stream()
                    .map(crew -> Crew.of(Course.findCourse(course), crew))
                    .toList();
            PairMatching pairMatching = PairMatching.of(crews, new MissionUtilsRandoms());
            pairMatching.start(level);
            outputView.print(OutputMessage.RESULT_PAIR_MATCHING_NOTICE.prependNewLineToMessage());
            outputView.print(pairMatching.getResultPairMatching());
            return 0;
        });
    }

    private void validateMissionContain(String level, String mission) {
        Level.findMission(level, mission);
    }

    private List<String> selectCourseCrew(String course) {
        if (course.equals(BACKEND)) {
            return fileReader.readAllLines(Path.of("src/main/resources/backend-crew.md"));
        }
        return fileReader.readAllLines(Path.of("src/main/resources/frontend-crew.md"));
    }
}
