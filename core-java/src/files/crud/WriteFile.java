package files.crud;

import java.io.FileWriter;
import java.io.IOException;

public class WriteFile {

    public static void writeFile(String fileName, String content) {
        try(FileWriter fw = new FileWriter(fileName)) {
            fw.write(content);
        } catch (IOException e) {
            IO.println("Exception occur at writeFile"+ e);
        }
    }
}
