package files.crud;

import java.io.File;

public class DeleteFile {
    public static void deleteFile(String fileName) {
        File file = new File(fileName);
        if(file.exists()) {
            file.delete();
            IO.println("File Deleted");
        }
    }
}
