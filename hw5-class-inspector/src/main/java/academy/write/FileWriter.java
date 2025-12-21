package academy.write;

import academy.exceptions.UnexpectedErrorException;
import java.io.IOException;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Path;

public class FileWriter {
    private static final String OUTPUT_FILE = "result";

    public static void write(String outputFormat, String result) {
        String extension = getExtension(outputFormat);
        Path path = Path.of(OUTPUT_FILE + extension);
        try (Writer writer = Files.newBufferedWriter(path)) {
            writer.write(result);
        } catch (IOException e) {
            System.exit(new UnexpectedErrorException("Failed to write to file " + path.toString()).getExitCode());
        }
    }

    private static String getExtension(String format) {
        if ("TEXT".equalsIgnoreCase(format)) {
            return ".txt";
        }
        if ("JSON".equalsIgnoreCase(format)) {
            return ".json";
        }
        throw new UnexpectedErrorException("Unknown format: " + format);
    }
}
