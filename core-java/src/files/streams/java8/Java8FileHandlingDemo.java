package files.streams.java8;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;

public class Java8FileHandlingDemo {
    public static void readFile(String fileName) {
        try {
            Files.lines(Paths.get(fileName)).forEach(line -> {
                IO.println(line);
            });
        } catch (IOException e) {
            IO.println("Exception occur at readFile"+e);
        }
    }

    public static void writeFile(String fileName, String content) {
        try {
            Files.write(Paths.get(fileName), content.getBytes(StandardCharsets.UTF_8));
        } catch (IOException e) {
            IO.println("Exception occur at writeFile"+e);
        }
    }
}
