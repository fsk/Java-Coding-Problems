package problems;

import com.sun.source.tree.Tree;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.function.Function;
import java.util.stream.Collectors;

import static java.util.stream.Collectors.toList;

/**
 * 1. Counting duplicate characters
 * */

public class Problem1 {
    public static void main(String[] args) {

        System.out.println(duplicateCharacters1("FurkanFa"));
        System.out.println(duplicateCharacters2("FurkanFa"));
        System.out.println(duplicateCharacters3("FurkanFa"));
    }


    public static int duplicateCharacters1(String s) {
        Map<Character, Integer> map = new HashMap<>();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (map.containsKey(c)) {
                map.put(c, map.get(c) + 1);
            }else {
                map.put(c, 1);
            }
        }
        int count = 0;
        for (Map.Entry<Character, Integer> entry : map.entrySet()) {
            if (entry.getValue() > 1) {
                count++;
            }
        }
        return count;
    }


    public static List<Integer> duplicateCharacters2(String s) {
        Map<Character, Integer> map = new HashMap<>();
        for (char item : s.toCharArray()) {
            map.compute(item, (_, v) -> (v == null) ? 1 : ++v);
        }
        return map.values().stream().collect(Collectors.groupingBy(Function.identity(), TreeMap::new, toList()))
                .lastEntry()
                .getValue();
    }


    public static Map<Character, Long> duplicateCharacters3(String s) {
        return s.chars().mapToObj(c -> (char) c).collect(Collectors.groupingBy(c -> c, Collectors.counting()));
    }
}