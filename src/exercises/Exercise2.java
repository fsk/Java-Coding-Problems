package exercises;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class Exercise2 {

    public static void main(String[] args) {


        String abc = "Furkan";

        System.out.println(abc.charAt(2));
        System.out.println(Integer.parseInt(String.valueOf(abc.charAt(2))));

        //Enter order is equal output order. Because this is thread safe.
        Map<String, Integer> map = new LinkedHashMap<>();
        map.put("A", 1);
        map.put("B", 2);
        map.put("C", 3);
        System.out.println(map);

    }
}
