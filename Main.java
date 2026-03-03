import java.nio.charset.StandardCharsets;
import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class Main {

    public static int countVowels(String text) {
        if (text == null || text.length() == 0) {
            return 0;
        }

        Set<Character> vowels = new HashSet<>();
        for (char c : "aąeęiouóyAĄEĘIOUÓY".toCharArray()) {
            vowels.add(c);
        }

        int counter = 0;
        for (int i = 0; i < text.length(); i++) {
            if (vowels.contains(text.charAt(i))) {
                counter++;
            }
        }

        return counter;
    }

    public static String removeDuplicates(String text) {
        if (text == null || text.length() == 0) {
            return "";
        }

        StringBuilder sb = new StringBuilder();
        char last = 0;

        for (char c : text.toCharArray()) {
            if (sb.length() == 0 || c != last) {
                sb.append(c);
                last = c;
            }
        }

        return sb.toString();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in, StandardCharsets.UTF_8);

        System.out.print("Podaj łańcuch znaków: ");
        String input = sc.nextLine();

        System.out.println("Liczba samogłosek: " + countVowels(input));
        System.out.println("Łańcuch bez powtórzeń: " + removeDuplicates(input));

        sc.close();
    }
}