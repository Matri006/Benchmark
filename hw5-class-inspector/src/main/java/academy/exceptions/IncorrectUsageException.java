package academy.exceptions;

public class IncorrectUsageException extends RuntimeException {
    public static final int EXIT_CODE = 2;

    public IncorrectUsageException(String message) {
        super(message);
    }

    public IncorrectUsageException(String message, Throwable cause) {
        super(message, cause);
    }

    public int getExitCode() {
        return EXIT_CODE;
    }
}
