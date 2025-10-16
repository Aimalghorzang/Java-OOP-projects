package javaoopsprojects;
import java.util.HashMap;
public class FirstNonRepeatingChar {
    public static Character findFirstNonRepeating(String s) {
        HashMap<Character, Integer> count = new HashMap<>();

        for (char c : s.toCharArray()) {
            count.put(c, count.getOrDefault(c, 0) + 1);
        }

        for (char c : s.toCharArray()) {
            if (count.get(c) == 1) {
                return c;
            }
        }
        return null; //
    }

    public static void main(String[] args) {
        String[] tests = {
                "Banana",
                "Java",
                "syntax",
                "programming",
                "aabbcc"
        };

        System.out.println("Finding first non-repeating characters:\n");

        for (String test : tests) {
            Character result = findFirstNonRepeating(test);

            if (result != null) {
                System.out.println("\"" + test + "\" -> '" + result + "'");
            } else {
                System.out.println("\"" + test + "\" -> None");
            }
        }
    }
}

