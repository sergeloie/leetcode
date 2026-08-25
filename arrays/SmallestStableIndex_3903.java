package arrays;

public class SmallestStableIndex_3903 {
    public int firstStableIndex(int[] nums, int k) {
        int length = nums.length;
        int[] stableScore = new int[length];
        int min = nums[length - 1];
        int max = nums[0];
        int[] maxs = new int[length];
        maxs[0] = max;
        for (int i = 1; i < length; i++) {
            maxs[i] = Math.max(max, nums[i]);
            max = maxs[i];
        }
        int[] mins = new int[length];
        mins[length - 1] = min;
        for (int i = length - 2; i >= 0 ; i--) {
            mins[i] = Math.min(min, nums[i]);
            min = mins[i];
        }

        for (int i = 0; i < length; i++) {
            stableScore[i] = maxs[i] - mins[i];
        }
        for (int i = 0; i < length; i++) {
            if (stableScore[i] <= k) {
                return i;
            }
        }
        return -1;
    }
}
