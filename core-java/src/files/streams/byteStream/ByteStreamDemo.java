package files.streams.byteStream;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

/**
 * Byte Streams
 * Work with raw binary data (like images, audio, and PDF files).
 * Examples: FileInputStream, FileOutputStream.
 */
public class ByteStreamDemo {
    public static void readFile(String fileName) {
        try(FileInputStream fis = new FileInputStream(fileName)) {
            int i;
            while ((i = fis.read()) != -1) {
                IO.println(i + "-" + (char) i);
            }
        } catch (FileNotFoundException e) {
            IO.println("File not found");
        } catch (IOException e) {
            IO.println("Exception occur at readFile"+ e);
        }
    }

    public static void writeFile(String filename, String content) {
        try(FileOutputStream fos = new FileOutputStream(filename)) {
            fos.write(content.getBytes());
        } catch (FileNotFoundException e) {
            IO.println("File not found");
        } catch (IOException e) {
            IO.println("Exception occur at writeFile"+ e);
        }
    }
}
