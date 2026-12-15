package level24.task18;

import java.io.Closeable;

class MagicArtifact implements Closeable {
    @Override
    public void close() {
        // Сообщение, подтверждающее автоматическое отключение артефакта
        System.out.println("Магический артефакт безопасно отключён");
    }
}
public class Solution {
    public static void main(String[] args) {
        try (MagicArtifact magicArtifact = new MagicArtifact()){
            System.out.println("Идёт работа с магическим артефактом");
        }
    }
}
