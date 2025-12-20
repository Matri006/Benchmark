package academy;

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
        // реализуйте логику по запуску
    }
}
