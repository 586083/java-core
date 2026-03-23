package files.streams.charStream;

import java.io.*;

public class CharStreamDemo {
    public void writeFile(String fileName, String content) {
        try(BufferedWriter bw = new BufferedWriter(new FileWriter(fileName))) {
            bw.write(content);
        } catch (IOException e) {
           IO.println("Exception occur at writeFile");
        }
    }
    public void readFile(String fileName) {
        try(BufferedReader br= new BufferedReader(new FileReader("fileName"))) {
            String line;
            while ((line = br.readLine()) != null ) {
                IO.println("data"+ line);
            }
        } catch (FileNotFoundException e) {
            IO.println("File not found");
        } catch (IOException e) {
            IO.println("Exception occur at readFile");
        }
    }
}
