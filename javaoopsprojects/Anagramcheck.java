package javaoopsprojects;
import java.util.Arrays;

public class Anagramcheck {
    public static void main(String[] args) {
        String str1 = "study";
        String str2 = "dusty";
        if (str1.length() != str2.length()) {
            System.out.println("\"" + str1 + "\" and \"" + str2 + "\" are not anagrams");
            return;
        }
        char[] arr1 = str1.toCharArray();
        char[] arr2 = str2.toCharArray();
        Arrays.sort(arr1);
        Arrays.sort(arr2);
        if (Arrays.equals(arr1, arr2)) {
            System.out.println("\"" + str1 + "\" and \"" + str2 + "\" are anagrams.");
        } else {
            System.out.println("\"" + str1 + "\" and \"" + str2 + "\" are not anagrams.");
        }
    }
}

