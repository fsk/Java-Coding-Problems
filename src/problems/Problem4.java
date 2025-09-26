package problems;

/**
 * 4. Checking whether a string contains only digits
 *
 */

public class Problem4 {

    public static void main(String[] args) {
        //System.out.println(isOnlyDigits1("12314123as"));
        System.out.println(isOnlyDigits2("12314123as"));
        System.out.println(isOnlyDigits3("12314123as"));
        System.out.println(isOnlyDigits4("12314123as"));
        System.out.println(isOnlyDigits5("12314123as"));
    }


    public static boolean isOnlyDigits1(String s) {
        int count = 0;
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) >= '0' && s.charAt(i) <= '9') {
                continue;
            }else {
                count++;
            }
        }

        return count == 0;
    }

    public static boolean isOnlyDigits2(String s) {
        int count = 0;
        for (int i = 0; i < s.length(); i++) {
            if (Character.isDigit(s.charAt(i))) {
                count++;
            }
        }

        return count == s.length();
    }

    public static boolean isOnlyDigits3(String s) {
        for (int i = 0; i < s.length(); i++) {
            if (!Character.isDigit(s.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    public static boolean isOnlyDigits4(String s) {
        return s.codePoints().allMatch(Character::isDigit);
    }

    public static boolean isOnlyDigits5(String s) {
        return s.codePoints().noneMatch(Character::isDigit);
    }

    public static boolean isOnlyDigits6(String s) {
        return s.matches("[0-9]+");
    }
}
