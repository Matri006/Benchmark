package academy;

import academy.validator.ArgumentsValidator;
import com.fasterxml.jackson.core.JsonProcessingException;
import picocli.CommandLine;
import picocli.CommandLine.Command;
import picocli.CommandLine.Option;

@Command(name = "ClassInspector", version = "1.0", mixinStandardHelpOptions = true)
public class Application implements Runnable {
    @Option(names = {"--class", "-c"},
    required = true,
    description = "Class name")
    private String className;
    @Option(names = {"--format", "-f"},
        description = "Output format"
    )
    private String outputFormat;

    public static void main(String[] args) {
        int exitCode = new CommandLine(new Application()).execute(args);
        System.exit(exitCode);
    }

    @Override
    public void run() {
        try {
            ArgumentsValidator validator = new ArgumentsValidator(className, outputFormat);
            validator.validate();
            Class<?> clazz = Class.forName(className);
            String result = ClassInspector.inspect(clazz, outputFormat);
            System.out.println(result);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
    }
}
