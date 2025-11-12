import java.util.function.Predicate;

public class TestPredicate {

    public static void printOnSuccessfulTest(int value, Predicate<Integer> test) {
        if (test.test(value)) {
            System.out.println(value);
        }
    }

    public static void main(String[] args) {

        // Print if less than 10
        printOnSuccessfulTest(7, n -> n < 10);

        // Print if even
        printOnSuccessfulTest(8, n -> n % 2 == 0);

        // Print if odd
        printOnSuccessfulTest(9, n -> n % 2 != 0);
    }
}
