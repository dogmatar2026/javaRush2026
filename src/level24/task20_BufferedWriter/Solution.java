package level24.task20_BufferedWriter;

import java.io.*;

public class Solution {
    public static void main(String[] args) {
        try (
                BufferedReader bufferedReader = new BufferedReader(new FileReader("level24/task20_BufferedWriter/ancient_manuscript.txt"));
                BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter("level24/task20_BufferedWriter/digital_archive.txt"))
        ) {
            String line;
            while ((line = bufferedReader.readLine()) != null){
                bufferedWriter.write(line);
            }

        } catch (IOException e) {
            System.out.println("Ошибка копирования рукописи!");
        }
    }
}
