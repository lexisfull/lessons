package lambda;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

public class Filter {

    /** Predicate выпоняет проверку какого либо элементв */
    public List<Integer>  filter(List<Integer> ints, Predicate<Integer> predicate) {
        List<Integer> result = new ArrayList<>();
        for (Integer num : ints) {
            if (predicate.test(num)) result.add(num);
        }
        return result;
    }

    /** Function выполняет какое-то действие над объектом */
    public <T, R> List<R> transform(List<T> nums, Function<T, R> function) {
        List<R> result = new ArrayList<>();
        for (T num : nums) result.add(function.apply(num));
        return result;
    }

    /** Consumer выполняет какое либо действие, ничего не возвращает */
    public <T> void forEach(List<T> items, Consumer<T> consumer) {
        for (T element : items) consumer.accept(element);
    }

    public List<Integer> getting(List<Integer> nums) {
        return filter(nums, n -> n > 0);
    }
}
