package problems;

import java.util.*;
import java.util.stream.Collectors;

public class Problem5 {

    public static void main(String[] args) {

        //System.out.println(vowelsAndConsonants1("Furkan"));
        //System.out.println(vowelsAndConsonants2("Furkan"));
        System.out.println(vowelsAndConsonants3("Furkan"));

    }


    public static Map<String, Integer> vowelsAndConsonants1(String s) {
        List<Character> vowels = Arrays.asList('a', 'e', 'i', 'o', 'u');
        Set<Character> characterSet = s.toLowerCase().chars().mapToObj(c -> (char) c).collect(Collectors.toSet());
        List<Character> characterList = new ArrayList<>(characterSet);
        int count = 0;
        for (int i = 0; i < characterSet.size(); i++) {
            if (vowels.contains(characterList.get(i))) {
                count++;
            }
        }
        Map<String, Integer> resultMap = new HashMap<>();
        resultMap.put("Vowels", count);
        resultMap.put("Consonants", s.length() - count);
        return resultMap;
    }

    public static Map<String, Integer> vowelsAndConsonants2(String s) {
        Set<Character> vowelSet = Set.of('a', 'e', 'i', 'o', 'u');
        int vowelCount = 0;
        String lowerCaseString = s.toLowerCase();
        for (int i = 0; i < lowerCaseString.length(); i++) {
            if (vowelSet.contains(lowerCaseString.charAt(i))) {
                vowelCount++;
            }
        }
        Map<String, Integer> resultMap = new HashMap<>();
        resultMap.put("vowels", vowelCount);
        resultMap.put("consonants", s.length() - vowelCount);
        return resultMap;
    }

    public static Map<String, Integer> vowelsAndConsonants3(String s) {
        List<Character> vowels = Arrays.asList('a', 'e', 'i', 'o', 'u');
        int vowelCount = (int) s.toLowerCase().chars().mapToObj(item -> (char)item).filter(vowels::contains).count();
        return Map.of("vowels", vowelCount, "consonants", s.length() - vowelCount);
    }
}
