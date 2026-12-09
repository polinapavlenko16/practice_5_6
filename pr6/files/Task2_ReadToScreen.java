package pr6.files;

import java.io.FileReader;
import java.io.IOException;

public class Task2_ReadToScreen {
    public static void main(String[] args) {
        try (FileReader reader = new FileReader("notes.txt")) {
            int c;
            while ((c = reader.read()) != -1) {
                System.out.print((char) c);
            }
        } catch (IOException e) {
            System.out.println("Ошибка чтения: " + e.getMessage());
        }
    }
}
