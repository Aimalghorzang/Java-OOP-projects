package javaoopsprojects;

import org.apache.poi.ss.formula.functions.Count;

import java.util.Locale;

public class Vowelcounter {
    public static void main(String[] args) {
        String str = "documentation";
        int count=0;
        for (int i =0 ; i< str.length();i ++){
            char ch = str.charAt(i);
            if (ch== 'a' || ch=='e'|| ch=='i' || ch== 'o'|| ch=='u'){
                count++;
            }
        }
        System.out.println("The String \"documentation\" has " + count + " vowels.");
    }
}
