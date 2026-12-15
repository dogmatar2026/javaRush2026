package level22.task20;

public record FixedUser(String name, int age) {
    @Override
    public String toString() {
        return "FixedUser{" +
                "name='" + name + '\'' +
                ", age=" + age +
                '}';
    }
}
