package exercises;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Exercise1 {

    public static void main(String[] args) {

        System.out.println(numberOfWordsInSentence(List.of("Furkan", "Sahin", "Kulaksiz")));

    }


    public static Map<String, Integer> numberOfWordsInSentence(List<String> sentence) {

        Map<String, Integer> map = new HashMap<>();
        for (String word : sentence) {
            if (map.containsKey(word)) {
                map.put(word, map.get(word) + 1);
            }else {
                map.put(word, 1);
            }
        }

        for (String word : sentence) {
            map.compute(word, (key, value) -> (value == null) ? 1 : ++value);
        }

        return map;
    }

}
