package intermediate.lang.wrapper.test;

import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;

public class LottoGenerator {

    private static final Random random = new Random();

    public static List<Integer> generate() {
        Set<Integer> set = new HashSet<>();
        while (set.size() < 6) {
            int i = random.nextInt(45) + 1;
            set.add(i);
        }
        return set.stream()
                .sorted()
                .toList();
    }

    public static void main(String[] args) {
        List<Integer> generate = generate();
        System.out.println(generate);
    }

}
