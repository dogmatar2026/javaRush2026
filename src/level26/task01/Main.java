package level26.task01;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        ArrayList<String> list = new ArrayList<>();
        list.add("Яблоко");
        list.add("Банан");
        list.add("Груша");

        System.out.println(list.toString());

        Map<String, Integer> map = new HashMap<>();
        map.put("Иван", 29);
        map.put("Мария", 21);
        map.put("Алексей", 19);
        System.out.println(map.toString());

    }
}
