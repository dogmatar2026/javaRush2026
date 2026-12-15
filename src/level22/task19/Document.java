package level22.task19;

public record Document(String doc) implements Printable{

    public void print() {
        System.out.println("Документ: " + doc);
    }
}
