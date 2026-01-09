package pairmatching.view;

import camp.nextstep.edu.missionutils.Console;

public class InputView {

    public String askUserInput(String message) {
        System.out.println(message);
        return missionReadLine();
    }

    public String missionReadLine() {
        return Console.readLine();
    }
}
