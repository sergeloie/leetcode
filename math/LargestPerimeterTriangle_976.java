package math;

import java.util.Arrays;

public class LargestPerimeterTriangle_976 {
    public int largestPerimeter(int[] nums) {
        Arrays.sort(nums);
        for (int i = nums.length -3; i >= 0 ; i--) {
            if (isTrianglePossible(nums[i], nums[i + 1], nums[i + 2])) {
                return nums[i] + nums[i + 1] + nums[i + 2];
            }
        }
        return 0;
    }
    private boolean isTrianglePossible(int a, int b, int c) {
        return a + b > c && a + c > b && b + c > a;
    }
}
