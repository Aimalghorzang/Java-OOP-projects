package javaoopsprojects;

public class AlphaCounter {
    public static int countAlpha(String str) {
        int count = 0;
        for (char c : str.toCharArray()) {
            if (Character.isLetter(c)) {
                count++;
            }
        }
        return count;
    }
    public static void main(String[] args) {
        String text = "java 21";
        System.out.println("Alpha characters: " + countAlpha(text));

    }}
