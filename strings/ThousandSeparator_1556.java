package strings;

public class ThousandSeparator_1556 {
    public String thousandSeparator(int n) {
        if (n < 1000) {
            return String.valueOf(n);
        }
        String str = String.valueOf(n);
        StringBuilder stringBuilder = new StringBuilder();
        int count = 0;
        for (int i = str.length() - 1; i >= 0 ; i--) {
            stringBuilder.append(str.charAt(i));
            if (count == 2 && i != 0) {
                stringBuilder.append(".");
                count = 0;
            } else {
                count++;
            }
        }
        return stringBuilder.reverse().toString();
    }
}
