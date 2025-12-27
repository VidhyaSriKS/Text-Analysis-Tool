import java.util.*;

public class Main {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n--- Text Analysis Tool ---");
            System.out.println("1. Convert to Lowercase");
            System.out.println("2. Word Frequency");
            System.out.println("3. Most Frequent Word");
            System.out.println("4. Check Pangram");
            System.out.println("5. Remove Duplicate Characters");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> toLowerCase();
                case 2 -> wordFrequency();
                case 3 -> mostFrequentWord();
                case 4 -> checkPangram();
                case 5 -> removeDuplicates();
                case 6 -> {
                    System.out.println("Exiting...");
                    return;
                }
                default -> System.out.println("Invalid choice!");
            }
        }
    }
    static void toLowerCase() {
        System.out.print("Enter text: ");
        String text = sc.nextLine();
        System.out.println("Result: " + text.toLowerCase());
    }
    static void wordFrequency() {
        System.out.print("Enter text: ");
        String text = sc.nextLine().toLowerCase();

        String[] words = text.split("\\s+");
        Map<String, Integer> map = new HashMap<>();

        for (String word : words) {
            map.put(word, map.getOrDefault(word, 0) + 1);
        }

        for (Map.Entry<String, Integer> e : map.entrySet()) {
            System.out.println(e.getKey() + " : " + e.getValue());
        }
    }
    static void mostFrequentWord() {
        System.out.print("Enter text: ");
        String text = sc.nextLine().toLowerCase();

        String[] words = text.split("\\s+");
        Map<String, Integer> map = new HashMap<>();

        for (String word : words) {
            map.put(word, map.getOrDefault(word, 0) + 1);
        }

        String maxWord = "";
        int maxCount = 0;

        for (String word : map.keySet()) {
            if (map.get(word) > maxCount) {
                maxWord = word;
                maxCount = map.get(word);
            }
        }

        System.out.println("Most Frequent Word: " + maxWord + " (" + maxCount + ")");
    }
    static void checkPangram() {
        System.out.print("Enter text: ");
        String text = sc.nextLine().toLowerCase();

        Set<Character> set = new HashSet<>();

        for (char c : text.toCharArray()) {
            if (c >= 'a' && c <= 'z') {
                set.add(c);
            }
        }

        if (set.size() == 26)
            System.out.println("It is a Pangram");
        else
            System.out.println("Not a Pangram");
    }
    static void removeDuplicates() {
        System.out.print("Enter text: ");
        String text = sc.nextLine();

        Set<Character> set = new LinkedHashSet<>();

        for (char c : text.toCharArray()) {
            set.add(c);
        }

        StringBuilder result = new StringBuilder();
        for (char c : set) {
            result.append(c);
        }

        System.out.println("Result: " + result);
    }
}
