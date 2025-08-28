package app;
import java.util.function.Function;

public class StringListProcessor {

    public static int countUppercase(String s) {
        int count = 0;
        for (char c : s.toCharArray()) {
            if (Character.isUpperCase(c)) {
                count++;
            }
        }
        return count;
    }

    public static void process(Function<String, Integer> function, String input) {
        System.out.println("Кількість великих літер: " + function.apply(input));
    }
}
