import java.io.*;
import java.nio.file.*;
import java.util.ArrayList;
import java.util.List;

public class Main {

    private static void copyFileUsingNIO(Path source, Path dest) throws IOException {
        Files.copy(source, dest, StandardCopyOption.REPLACE_EXISTING);
    }

    public static void main(String[] args) {
        try {
            System.out.println("Создание тестовых файлов");
            Path file1 = Paths.get("file1.txt");
            Path file2 = Paths.get("file2.txt");

            List<String> lines1 = new ArrayList<>();
            for (int i = 0; i < 50000; i++) {
                lines1.add("Строка " + i + " в первом файле для тестирования копирования");
            }
            Files.write(file1, lines1, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);

            List<String> lines2 = new ArrayList<>();
            for (int i = 0; i < 50000; i++) {
                lines2.add("Строка " + i + " во втором файле для тестирования копирования");
            }
            Files.write(file2, lines2, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);

            System.out.println("Файлы созданы:");

            // СИНХРОННОЕ КОПИРОВАНИЕ
            System.out.println("\nСИНХРОННОЕ КОПИРОВАНИЕ");
            copyFileUsingNIO(file1, Paths.get("sync_copy1.txt"));
            System.out.println("Скопирован file1 - sync_copy1.txt");

            copyFileUsingNIO(file2, Paths.get("sync_copy2.txt"));
            System.out.println("Скопирован file2 - sync_copy2.txt");

            // АСИНХРОННОЕ КОПИРОВАНИЕ
            System.out.println("\nАСИНХРОННОЕ КОПИРОВАНИЕ");

            Thread thread1 = new Thread(() -> {
                try {
                    copyFileUsingNIO(file1, Paths.get("async_copy1.txt"));
                    System.out.println("Поток 1: Скопирован file1 - async_copy1.txt");
                } catch (IOException e) {
                    e.printStackTrace();
                }
            });

            Thread thread2 = new Thread(() -> {
                try {
                    copyFileUsingNIO(file2, Paths.get("async_copy2.txt"));
                    System.out.println("Поток 2: Скопирован file2 - async_copy2.txt");
                } catch (IOException e) {
                    e.printStackTrace();
                }
            });

            thread1.start();
            thread2.start();
            thread1.join();
            thread2.join();

            System.out.println("\nКопирование завершено");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}