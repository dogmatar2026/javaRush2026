package level22.task19;



public class Main {
    public static void main(String[] args) {
        Printable doc = new Document("Привет из record-класса!");

        // Демонстрация работы: печать содержимого документа
        ((Document) doc).print();
    }
}
