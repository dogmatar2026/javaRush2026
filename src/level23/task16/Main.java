package level23.task16;

public class Main {
    public static void main(String[] args) {
        Programmer programmer = new Programmer("Алиса");

        // Поручаем работу и сдачу отчёта
        programmer.work();
        programmer.report();
        System.out.println();
    }
}
