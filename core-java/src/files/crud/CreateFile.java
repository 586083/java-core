package files.crud;

import java.io.File;

public class CreateFile {

    public static void createFile(String fileName) {
        try {
            File file = new File(fileName);
            if (!file.exists()) {
                IO.println("File created");
                file.createNewFile();
            } else {
                IO.println("File already created");
            }
        } catch (Exception e) {
            IO.println("Exception occur at createFile" + e);
        }
    }
}
