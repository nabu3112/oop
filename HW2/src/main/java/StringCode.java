import java.util.HashSet;
import java.util.Set;

// CS108 HW1 -- String static methods

public class StringCode {

    /**
     * Given a string, returns the length of the largest run.
     * A a run is a series of adajcent chars that are the same.
     *
     * @param str
     * @return max run length
     */
    public static int maxRun(String str) {
        if (str.equals("")) {
            return 0;
        }
        int max_count = 1;
        int count = 1;
        for (int i = 1; i < str.length(); i++) {
            if (str.charAt(i) == str.charAt(i - 1)) {
                count++;
            } else {
                if (count > max_count) {
                    max_count = count;
                }
                count = 1;
            }
        }
        if (count > max_count) {
            max_count = count;
        }
        return max_count;
    }


    /**
     * Given a string, for each digit in the original string,
     * replaces the digit with that many occurrences of the character
     * following. So the string "a3tx2z" yields "attttxzzz".
     *
     * @param str
     * @return blown up string
     */
    public static String blowup(String str) {
        StringBuilder result = new StringBuilder("");
        int n = str.length();
        for (int i = 0; i < n; i++) {
            if (str.charAt(i) >= '0' && str.charAt(i) <= '9' && i < n - 1) {
                for (int j = 1; j <= str.charAt(i) - '0'; j++) {
                    result.append(str.charAt(i + 1));
                }
            } else if (str.charAt(i) >= '0' && str.charAt(i) <= '9' && i == n - 1) {
                continue;
            } else {
                result.append(str.charAt(i));
            }
        }
        return result.toString();
    }

    /**
     * Given 2 strings, consider all the substrings within them
     * of length len. Returns true if there are any such substrings
     * which appear in both strings.
     * Compute this in linear time using a HashSet. Len will be 1 or more.
     */
    public static boolean stringIntersect(String a, String b, int len) {
        if (len > a.length() || len > b.length()) {
            return false;
        }
        Set<String> set = new HashSet<>();
        for (int i = 0; i < a.length() - len + 1; i++) {
            set.add(a.substring(i, i + len));
        }
        for (int i = 0; i < b.length() - len + 1; i++) {
            if (set.contains(b.substring(i, i + len))) {
                return true;
            }
        }
        return false;
    }
}
