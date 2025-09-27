package problems;

import java.util.Arrays;
import java.util.StringJoiner;
import java.util.stream.Collectors;

/**
 * 9. Joining multiple strings with a delimiter
 */

public class Problem9 {

    public static void main(String[] args) {
        System.out.println(method1("-", "Furkan", "Sahin", "Kulaksiz"));
        System.out.println(method3("-", "Furkan", "Sahin", "Kulaksiz"));
        System.out.println(method4("-", "Furkan", "Sahin", "Kulaksiz"));
    }

    public static String method1(String delimiter, String... args) {
        StringBuilder sb = new StringBuilder();
        int i;
        for (i = 0;  i < args.length - 1 ; i++) {
            sb.append(args[i]).append(delimiter);
        }
        sb.append(args[i]);
        return sb.toString();
    }

    public static String method2(String delimiter, String... args) {
        StringJoiner joiner = new StringJoiner(delimiter);
        for (String s : args) {
            joiner.add(s);
        }
        return joiner.toString();
    }

   public static String method3(String delimiter, String... args) {
        return String.join(delimiter, args);
   }

   public static String method4(String delimiter, String... args) {
       return Arrays.stream(args, 0, args.length ).collect(Collectors.joining(delimiter));
   }
}
