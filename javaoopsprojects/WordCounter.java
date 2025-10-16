package javaoopsprojects;

public class WordCounter {
    public static void main(String[] args) {
        String str= " Syntax learning center";
        str=str.trim();
        if (str.isEmpty()){
            System.out.println("Number of words: 0");
            return;
        }
        String[] words = str.split("\\s+");
        System.out.println("Input: \"" + str + "\"");
        System.out.println("Number of words: " + words.length);
    }


}
