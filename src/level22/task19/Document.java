package level22.task19;

public record Document(String s) implements Printable {

    public void print() {
        System.out.println(s);
    }
}
