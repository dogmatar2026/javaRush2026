package level22.task20;

public class Product {
    private String productName;

    // Конструктор, который обязательно принимает имя товара
    public Product(String productName) {
        // Сразу сохраняем переданное имя в приватное поле
        this.productName = productName;
    }

    // Геттер для чтения имени товара (само поле остаётся private)
    public String getProductName() {
        return productName;
    }
}
