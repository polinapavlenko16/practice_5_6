package pr6.files;

import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class Task1_WriteFromKeyboard {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите текст для записи в файл: ");
        String text = scanner.nextLine();

        try (FileWriter writer = new FileWriter("notes.txt", false)) {
            writer.write(text);
            System.out.println("Текст записан в файл notes.txt");
        } catch (IOException e) {
            System.out.println("Ошибка записи: " + e.getMessage());
        }
    }
}
