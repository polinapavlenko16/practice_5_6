package pr6.files;

import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class Task3_ReplaceFileContent {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите новый текст для замены содержимого файла: ");
        String newText = scanner.nextLine();

        try (FileWriter writer = new FileWriter("notes.txt", false)) {
            writer.write(newText);
            System.out.println("Содержимое файла заменено.");
        } catch (IOException e) {
            System.out.println("Ошибка записи: " + e.getMessage());
        }
    }
}
