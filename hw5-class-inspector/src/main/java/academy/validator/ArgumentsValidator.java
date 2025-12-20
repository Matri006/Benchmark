package academy.validator;

import academy.exceptions.IncorrectUsageException;

public class ArgumentsValidator {
    private static String className;
    private static String outputFormat;
    private enum outputFormats{
        TEXT,
        JSON
    }
    public ArgumentsValidator(String className, String outputFormat){
        this.className = className;
        this.outputFormat = outputFormat;
    }
    public static void validate(){
        if(!validateFormat() || !validateClassName()){
            System.exit(new IncorrectUsageException("Validation error").getExitCode());
        }
    }
    private static boolean validateFormat(){
        if (outputFormat == null) return false;
        try {
            outputFormats.valueOf(outputFormat.toUpperCase());
            return true;
        } catch (IllegalArgumentException e) {
            return false;
        }
    }
    private static boolean validateClassName() throws IncorrectUsageException {
        if (className == null || className.trim().isEmpty()) {
            return false;
        }
        String trimmedClassName = className.trim();
        validateClassExists(trimmedClassName);
        return true;
    }
    private static void validateClassExists(String className) throws IncorrectUsageException {
        try {
            Class<?> clazz = Class.forName(className);
        } catch (ClassNotFoundException e) {
            throw new IncorrectUsageException(
                String.format("Class not found: + ", className),
                e
            );
        } catch (NoClassDefFoundError e) {
            throw new IncorrectUsageException(
                String.format("Class '%s' found but has unresolved dependencies: %s",
                    className, e.getMessage()),
                e
            );
        } catch (ExceptionInInitializerError e) {
            throw new IncorrectUsageException(
                String.format("Class '%s' failed to initialize: %s",
                    className, e.getException().getMessage()),
                e.getException()
            );
        } catch (Throwable e) {
            throw new IncorrectUsageException(
                String.format("Error loading class '%s': %s", className, e.getMessage()),
                e
            );
        }
    }
}
