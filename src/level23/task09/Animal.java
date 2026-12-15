package level23.task09;

public class Animal {
    // Защищённый метод: доступен внутри класса, его наследникам и классам в том же пакете
    protected void makeSound() {
        System.out.println("Some sound");
    }
}
