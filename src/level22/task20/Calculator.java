package level22.task20;

public class Calculator {
    public void calculate() {
        int a = 10;
        int b = 5;

        // Пример вычислений
        int lastResult = a * b + (a - b);

        // Объявить printResult() прямо здесь, внутри calculate(), нельзя: javac ответит
        // "illegal start of expression" — методы объявляются только на уровне класса.

    }

    void printResult() {

    }

    //printResult(); // выносим печать результата в отдельный метод уровня класса
    // Метод объявлен на уровне класса (как и должно быть), а не внутри calculate()


    // Небольшая демонстрация работы
    public static void main(String[] args) {
        new Calculator().calculate();
    }
}
