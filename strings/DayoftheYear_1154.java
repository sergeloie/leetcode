package strings;

import java.util.Arrays;
import java.util.List;

public class DayoftheYear_1154 {
    public int dayOfYear(String date) {
        List<Integer> parsedDate = Arrays.stream(date.split("-"))
                .map(Integer::parseInt)
                .toList();
        boolean isLeapYear = isLeapYear(parsedDate.getFirst());
        int count = 0;
        for (int i = 1; i < parsedDate.get(1); i++) {
            count += getDaysCount(i, isLeapYear);
        }
        count += parsedDate.getLast();
        return count;
    }

    public boolean isLeapYear(int year) {
        if (year % 4 != 0) {
            return false;
        }
        if (year % 400 == 0) {
            return true;
        }
        return year % 100 != 0;
    }

    private int getDaysCount(int month, boolean isLeapYear) {
        return switch (month) {
            case 1, 3, 5, 7, 8, 10, 12 -> 31;
            case 2 -> isLeapYear ? 29 : 28;
            case 4, 6, 9, 11 -> 30;
            default -> throw new IllegalStateException("Unexpected value: " + month);
        };
    }
}
