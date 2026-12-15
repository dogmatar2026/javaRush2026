package level23.task14;

public class Main {
    public static void main(String[] args) {
        Shape[] canvas = new Shape[2];
        canvas[0] = new Circle();
        canvas[1] = new Square();

        for (Shape shape: canvas){
            shape.printType();
        }
    }
}
