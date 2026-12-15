package level24.task17;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Solution {
    public static void main(String[] args){
        try (BufferedReader buffer = new BufferedReader(new FileReader("article_text.txt"))) {
            String value = buffer.readLine();
            System.out.println(value);
        }catch (IOException e) {
            System.out.println("Ошибка чтения статьи!");
        }
    }
}
