package matrix;

public class DeleteColumnstoMakeSorted_944 {
    public int minDeletionSize(String[] strs) {
        int count = 0;
        int y = strs.length - 1;
        int x = strs[0].length() - 1;
        for (int i = 0; i <= x; i++) {
            char prev = strs[0].charAt(i);
            for (int j = 1; j <= y; j++) {
                char current = strs[j].charAt(i);
                if (current < prev) {
                    count++;
                    break;
                }
                prev = current;
            }
        }
        return count;
    }
}
