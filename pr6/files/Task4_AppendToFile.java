package pr6.files;

import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class Task4_AppendToFile {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите текст для добавления в конец файла: ");
        String appendText = scanner.nextLine();

        try (FileWriter writer = new FileWriter("notes.txt", true)) {
            writer.append('\n');
            writer.append(appendText);
            System.out.println("Текст добавлен в конец файла.");
        } catch (IOException e) {
            System.out.println("Ошибка записи: " + e.getMessage());
        }
    }
}
