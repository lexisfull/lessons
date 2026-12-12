package lambda;

import java.util.function.BiFunction;

public class Calculate {


    public int action(int a, int b, BiFunction<Integer, Integer, Integer> fu) {
        return fu.apply(a, b);
    }


    public int actions(int a, int b, char c) throws IllegalArgumentException {
        return switch (c) {
            case '+' -> action(a, b, Integer::sum);
            case '-' -> action(a, b, (x, y) -> x - y);
            default -> throw new IllegalArgumentException();
        };
    }
}
