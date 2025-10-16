package javaoopsprojects;


public class FilterString {
    public static void main(String[] args) {
        String[] list = {"Apple", "Banana", "Avocado", "Cherry", "Apricot"};

        System.out.println("Words starting with 'A' in lowercase:");

        for (int i = 0; i < list.length; i++) {
            if (list[i].startsWith("A")) {
                System.out.println(list[i].toLowerCase());
            }
        }
    }
}
    