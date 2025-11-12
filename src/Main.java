import java.util.function.Predicate;

public class Main {

    public static void printOnSuccessfulTest(String s, Predicate<String> test) {
        if (test.test(s)) {
            System.out.println(s);
        }
    }

    public static void main(String[] args) {

        // Print if less than 10
        printOnSuccessfulTest("Madam", s -> s.endsWith("!"));

        // Print if even
        printOnSuccessfulTest("Hi", s -> s.startsWith("A"));

        // Print if odd
        printOnSuccessfulTest("Hello", s -> s.contains(" "));
    }
}
