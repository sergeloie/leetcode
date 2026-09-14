package array;

import java.util.Arrays;
import java.util.Set;
import java.util.stream.Collectors;

public class FairCandySwap_888 {
    public int[] fairCandySwap(int[] aliceSizes, int[] bobSizes) {
        int aliceSum = Arrays.stream(aliceSizes).sum();
        int bobSum = Arrays.stream(bobSizes).sum();
        int diff = (aliceSum - bobSum) / 2;

        Set<Integer> bobSet = Arrays.stream(bobSizes).boxed().collect(Collectors.toSet());
        for (int a : aliceSizes) {
            int f = a - diff;
            if (bobSet.contains(f)) {
                return new int[]{a, f};
            }
        }
        return new int[]{0,0};
    }
}
