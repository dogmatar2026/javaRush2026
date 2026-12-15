package level25.task04;

public class Main {
    public static void main(String[] args) {
        Pressable pressable = new Pressable() {
            @Override
            public void activateEngine() {
                System.out.println("Двигатели запущены! Мы летим к звёздам!");
            }
        };
        pressable.activateEngine();
    }
}
