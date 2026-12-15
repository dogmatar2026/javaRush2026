package level24.task14;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Solution {
    public static void main(String[] args){
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader("game_config.txt"));
                String value = bufferedReader.readLine();
                int number = Integer.parseInt(value);
            System.out.println(number);
            } catch (IOException | NumberFormatException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }


}
