package array;

import java.util.Arrays;
import java.util.TreeMap;
import java.util.function.Function;
import java.util.stream.Collectors;

public class FindLuckyIntegerinanArray_1394 {
    public int findLucky(int[] arr) {
        TreeMap<Integer, Long> map = Arrays.stream(arr)
                .boxed()
                .collect(Collectors.groupingBy(Function.identity(), TreeMap::new, Collectors.counting()));
        for (Integer n : map.descendingKeySet()) {
            if (n.longValue() == map.get(n)) {
                return n;
            }
        }
        return -1;
    }
}
