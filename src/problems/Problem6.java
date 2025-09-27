package problems;

/**
 * 6. Counting the occurrences of a certain character
 *
 */

public class Problem6 {

    public static void main(String[] args) {
        System.out.println(countCertainChars1("ankara", 'k'));
    }

    public static int countCertainChars1(String s, char c) {
        String lowerCaseString = s.toLowerCase();
        int count = 0;
        for(int i = 0; i < lowerCaseString.length(); i++) {
            if (lowerCaseString.charAt(i) == c) {
                count++;
            }
        }
        return count;
    }

    public static int countCertainChars2(String s, char c) {
         return (int)s.toLowerCase().chars().mapToObj(item -> (char) item).filter(item -> item == c).count();
    }

    public static int countCertainChars3(String s, char c) {
        return s.length() - s.replace(String.valueOf(c), "").length();
    }

}
