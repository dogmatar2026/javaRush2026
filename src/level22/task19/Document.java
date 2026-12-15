package level22.task19;

public record Document(String doc) implements Printable{
    @Override
    public void print() {
        System.out.println("Документ: " + doc);
    }
}
