package problems;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * 2. Finding the first non-repeated character
 */

public class Problem2 {

    public static void main(String[] args) {

        //System.out.println(firstNonRepeatingChar("ffurkan"));
        //System.out.println(firstNonRepeatingChar2("ffurkan"));
        System.out.println(firstNonRepeatingChar3("ffuurnkaaaaan"));

    }


    public static char firstNonRepeatingChar(String s) {

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (s.indexOf(c) == s.lastIndexOf(c)) {
                return c;
            }
        }
        return '\0';
    }


    public static char firstNonRepeatingChar2(String s) {

        char[] charArray = s.toCharArray();
        Map<Character, Integer> linkedHashMap = new LinkedHashMap<>();
        for (char c : charArray) {
            if (linkedHashMap.containsKey(c)) {
                linkedHashMap.put(c, linkedHashMap.get(c) + 1);
            } else {
                linkedHashMap.put(c, 1);
            }
        }

        /**    Solution -1-
         *     for (Map.Entry<Character, Integer> entry : linkedHashMap.entrySet()) {
         *         if (entry.getValue() == 1) {
         *             return entry.getKey();
         *         }
         *     }
         */

        /**
         * Solution -2-
         */
        return linkedHashMap.entrySet().stream().min(Map.Entry.comparingByValue(Comparator.naturalOrder())).orElseThrow().getKey();

        /**
         * Solution -3-
         */
        //return linkedHashMap.entrySet().stream().min(Map.Entry.comparingByValue(Comparator.comparingInt(item -> item))).orElseThrow().getKey();

    }


    private static char firstNonRepeatingChar3(String s) {

        Map<Character, Long> res = s.codePoints()
                .mapToObj(item -> (char) item)
                .collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()));

        int cp = res.entrySet().stream().filter(e -> e.getValue() == 1L)
                .findFirst()
                .map(Map.Entry::getKey)
                .orElse(Character.MIN_VALUE);

        return (char) cp;

    }







}
