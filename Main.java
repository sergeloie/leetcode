import array.FairCandySwap_888;

import java.io.IOException;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) throws IOException {
        var klass = new FairCandySwap_888();
        int[] aliseSizes = new int[]{2};
        int[] bobSizes = new int[]{1,3};
;        System.out.println(Arrays.toString(klass.fairCandySwap(aliseSizes, bobSizes)));
    }
}


