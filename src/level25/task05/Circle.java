package level25.task05;

public class Circle extends Shape {

    private int radius;
    @Override
    public void printType() {
        System.out.println("Круг");
    }

    @Override
    public String calculateSurface() {
        return String.valueOf(Math.PI * radius * radius);
    }

    public Circle(int radius) {
        this.radius = radius;
    }
}
