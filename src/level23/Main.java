package level23;

public class Main {
    public static void main(String[] args) {
        OverloadDemo demo = new OverloadDemo();

        int value = 5; // Явно используем тип long

        // Здесь Java выберет перегрузку print(double),
        demo.print(value); // Ожидаемый вывод: "double: 5.0"
    }
}
