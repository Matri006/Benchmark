package academy.exceptions;

public class UnexpectedErrorException extends RuntimeException {
    public static final int EXIT_CODE = 1;

    public UnexpectedErrorException(String message) {
        super(message);
    }

    public UnexpectedErrorException(String message, Throwable cause) {
        super(message, cause);
    }

    public int getExitCode() {
        return EXIT_CODE;
    }
}
