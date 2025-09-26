package problems;

import java.util.Arrays;

/**
 * 3. Reversing letters and words
 */
public class Problem3 {

    public static void main(String[] args) {

        System.out.println(reverseString1("Furkan Sahin"));
        System.out.println(reverseString2("Furkan Sahin"));
        reverseString3("Furkan Sahin");
        System.out.println(reverseString4("Furkan Sahin"));

    }


    public static String reverseString1(String s) {
        return new StringBuilder(s).reverse().toString();
    }

    public static String reverseString2(String s) {
        char[] charArray = s.toCharArray();
        StringBuilder builder = new StringBuilder();
        for (int i = charArray.length - 1; i >= 0; i--) {
            builder.append(charArray[i]);
        }
        return builder.toString();
    }

    public static void reverseString3(String s) {
        char[] charArray = s.toCharArray();
        for (int i = charArray.length - 1; i >= 0; i--) {
            System.out.printf("%c", charArray[i]);
        }
    }

    public static String reverseString4(String s) {
        return s.chars()
                .mapToObj(c -> String.valueOf((char)c))
                .reduce("", (res, c) -> c + res);
    }


}
