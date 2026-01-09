package pairmatching.common.retry;

import java.util.function.Supplier;
import pairmatching.message.developer.DeveloperErrorMessage;

public class RetryExecutor {

    private RetryExecutor() {
        throw new AssertionError(DeveloperErrorMessage.CANNOT_INSTANCE_CLASS.format(RetryExecutor.class.getName()));
    }

    public static <T> T retryUntilValid(Supplier<T> supplier) {
        do {
            try {
                return supplier.get();
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        } while (true);
    }
}
