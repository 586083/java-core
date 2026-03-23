package files.crud;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class ReadFile {

    public static void readFile(String fileName) {
        File file = new File(fileName);
        try(Scanner sc = new Scanner(file)) {
            while (sc.hasNextLine()) {
                String data = sc.nextLine();
                IO.println("File data"+ data);
            }
        } catch (FileNotFoundException e) {
            IO.println("File not found");
        }
    }
}
