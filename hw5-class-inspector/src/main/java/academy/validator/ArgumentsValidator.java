package academy.validator;

import academy.exceptions.IncorrectUsageException;

public class ArgumentsValidator {
    private String className;
    private String outputFormat;

    private enum outputFormats {
        TEXT,
        JSON
    }

    public ArgumentsValidator(String className, String outputFormat) {
        this.className = className;
        this.outputFormat = outputFormat;
    }

    public void validate() {
        if (!validateFormat() || !validateClassName()) {
            System.exit(new IncorrectUsageException("Validation error").getExitCode());
        }
    }

    private boolean validateFormat() {
        if (outputFormat == null) return false;
        try {
            outputFormats.valueOf(outputFormat.toUpperCase());
            return true;
        } catch (IllegalArgumentException e) {
            return false;
        }
    }

    private boolean validateClassName() throws IncorrectUsageException {
        if (className == null || className.trim().isEmpty()) {
            return false;
        }
        String trimmedClassName = className.trim();
        if (!validateClassExists(trimmedClassName)) {
            return false;
        }
        return true;
    }

    private boolean validateClassExists(String className) throws IncorrectUsageException {
        try {
            Class.forName(className);
        } catch (Throwable e) {
            return false;
        }
        return true;
    }
}
