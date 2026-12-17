package level26.task03;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<String> list = new ArrayList<>();
        list.add("Математика");
        list.add("Физика");
        list.add("Информатика");
        list.add(0, "Английский");
        list.remove("Физика");
        list.stream().forEach(r -> System.out.println(r));


        List<String> list2 = new ArrayList<>();
        list2.add("Титаник");
        list2.add("Матрица");
        list2.add("Интерстеллар");
        list2.add("Матрица");

        System.out.println(list2.indexOf("Матрица"));
        System.out.println(list2.contains("Аватар"));

        list2.clear();
        System.out.println(list2);
    }
}
