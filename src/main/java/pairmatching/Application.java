package pairmatching;

import pairmatching.view.FileReader;
import pairmatching.view.InputView;
import pairmatching.view.OutputView;

public class Application {
    public static void main(String[] args) {
        // TODO 구현 진행
        InputView inputView = new InputView();
        OutputView outputView = new OutputView();
        FileReader fileReader = new FileReader();
        pairMatchingController controller = new pairMatchingController(inputView, outputView, fileReader);
        controller.run();
    }
}
