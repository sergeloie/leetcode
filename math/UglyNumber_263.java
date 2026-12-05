package math;

public class UglyNumber_263 {
    public boolean isUgly(int n) {
        if (n <= 0) {
            return false;
        }
        if (n <= 6) {
            return true;
        }
        n = div(n, 2);
        n = div(n, 3);
        n = div(n, 5);
        return n == 1;
    }

    private int div(int number, int divider) {
        while (number % divider == 0) {
            number = number / divider;
        }
        return number;
    }
}
