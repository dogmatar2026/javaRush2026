package level25.task05;

public class Square extends Shape {

    private int sideLength;
    @Override
    public void printType() {
        System.out.println("Квадрат");
    }

    @Override
    public String calculateSurface() {
        return String.valueOf(sideLength * sideLength);
    }

    public Square(int sideLength) {
        this.sideLength = sideLength;
    }


}
