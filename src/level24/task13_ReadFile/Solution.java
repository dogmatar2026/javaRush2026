package level24.task13_ReadFile;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class Solution {
    public static void main(String[] args) {
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader("daily_transactions.txt"));

            String line  = bufferedReader.readLine();
            int number = Integer.parseInt(line);
            System.out.println("Число: " + number);
            bufferedReader.close();
        } catch (FileNotFoundException e) {
            System.out.println("Секретный документ не найден!");
        } catch (IOException e) {
            System.out.println("Ошибка доступа к архиву!");
        }
        // try-with-resources автоматически закроет файл даже при ошибках

        // Читаем первую строку из файла


        // Пустой файл или отсутствие первой строки считаем некорректными данными


        // Пытаемся преобразовать строку в целое число


        // Успешный сценарий: по условию ничего не выводим
        // (можно было бы вывести total, но этого не требуют)

        // Отдельный план для ситуации, когда файла нет

        // Отдельный план для некорректных данных в первой строке

        // Любые другие проблемы ввода-вывода при чтении файла

    }
}
