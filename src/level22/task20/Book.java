package level22.task20;

public class Book {
    private final String title;

    public Book(String title) {
        this.title = title;
    }

    // Метод, который мы будем пытаться вызвать у null-ссылки
    public String getTitle() {
        return title;
    }
}
