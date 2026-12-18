package level26.task05;

import java.util.TreeMap;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        Map<String, Integer> map = new TreeMap<>();
        map.put("Monday", 1);
        map.put("Tuesday", 2);
        map.put("Wednesday", 3);
        for (Map.Entry entry: map.entrySet()){
            System.out.println(String.format("День: %s, Номер: %s", entry.getKey(), entry.getValue()));
        }


        Map<String, Integer> map2 = new TreeMap<>();
        map2.put("pear", 6);
        map2.put("apple", 2);
        map2.put("banana", 4);
        for (Map.Entry entry: map2.entrySet()){
            System.out.println(String.format("Фрукт: %s, Количество: %s", entry.getKey(), entry.getValue()));
        }

    }
}
