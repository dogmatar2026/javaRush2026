package level24.task16;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;



public class Solution {
    public static void main(String[] args){
        System.out.println("Фоновая служба логирования запущена.");

        try {
            File file = new File("/path/directory");
            // Создаём временную директорию и намеренно используем её как путь к "файлу" лога.
            if (!file.exists())
                file.mkdirs();
            saveEvent("", file.toPath());
            // Симулируем запись важного события в лог-файл
            // До этой строки выполнение не дойдёт из-за выброшенного выше исключения
            writeLog(file.toPath(), "");
        } catch (IOException e) {
            // Блок catch не пустой — здесь печатается полный стек вызовов.
            e.printStackTrace();

        }

        System.out.println("Демонстрация завершена.");
    }

    // Бизнес-уровень: сохранение события делегирует фактическую запись.
    private static void saveEvent(String message, Path logFile) throws IOException {
        writeLog(logFile, message);
    }

    // Низкоуровневый метод: попытка записи в указанный путь.
    private static void writeLog(Path logFile, String text) throws IOException {
        // Пытаемся записать строку. В нашей демонстрации logFile указывает на директорию - будет исключение
        Files.writeString(logFile, text + System.lineSeparator(), StandardOpenOption.CREATE, StandardOpenOption.APPEND);
    }

}
