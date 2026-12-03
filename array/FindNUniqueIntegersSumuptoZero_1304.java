package array;

public class FindNUniqueIntegersSumuptoZero_1304 {
    public int[] sumZero(int n) {
        int size = n / 2;
        int[] result = new int[n];
        for (int i = 0; i < size; i++) {
            result[i * 2] = i + 1;
            result[i * 2 + 1] = -(i + 1);
        }
        return result;
    }
}
