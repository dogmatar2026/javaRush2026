package level25.task09;

public class Main {
    public static void main(String[] args) {
        UserAccessService service = new UserAccessService();

        try {
            // Имитация неудачной попытки входа: неверный пароль
            service.authenticateUser("agent007", "wrong1");

            // Если исключения не было — доступ разрешен
            System.out.println("Доступ разрешён.");
        } catch (SecurityBreachException e) {
            // Перехватываем по базовому типу — демонстрация полиморфизма
            System.out.println("Произошёл сбой безопасности: " + e.getMessage());
        }
    }

}
