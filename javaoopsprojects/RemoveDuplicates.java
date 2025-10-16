package javaoopsprojects;
import java.util.*;
public class RemoveDuplicates {
    public static void main(String[] args) {
        ArrayList<Integer> numbers = new ArrayList<>();
        numbers.add(4);
        numbers.add(3);
        numbers.add(4);
        numbers.add(2);  // duplicate!
        numbers.add(3);  // duplicate!
        numbers.add(9);

        System.out.println("Original ArrayList:");
        System.out.println(numbers);

        LinkedHashSet<Integer> set = new LinkedHashSet<>(numbers);
        System.out.println("\nLinkedHashSet (no duplicates):");
        System.out.println(set);

        ArrayList<Integer> uniqueNumbers = new ArrayList<>(set);

        System.out.println("\nFinal ArrayList (no duplicates):");
        System.out.println(uniqueNumbers);

    }
}


