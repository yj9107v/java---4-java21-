package pairmatching;

import pairmatching.message.user.OutputMessage;
import pairmatching.view.FileReader;
import pairmatching.view.InputView;
import pairmatching.view.OutputView;

public class pairMatchingController {

    private final InputView inputView;
    private final OutputView outputView;
    private final FileReader fileReader;

    public pairMatchingController(InputView inputView, OutputView outputView, FileReader fileReader) {
        this.inputView = inputView;
        this.outputView = outputView;
        this.fileReader = fileReader;
    }

    public void run() {
        while (true) {
            outputView.print(OutputMessage.SELECT_FUNCTION_NOTICE.getMessage());

            String selectFunction = inputView.missionReadLine();
        }
    }
}
