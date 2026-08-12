package arrays;

import java.util.Arrays;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class NRepeatedElementinSize2NArray_961 {
    public int repeatedNTimes(int[] nums) {
        Map<Integer, Long> map = Arrays.stream(nums)
                .boxed()
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

        return map.entrySet().stream()
                .filter(entry -> entry.getValue() == nums.length / 2)
                .map(Map.Entry::getKey)
                .findAny().get();

    }
}
