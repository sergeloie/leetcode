package array;

public class FindtheTownJudge_997 {
    public int findJudge(int n, int[][] trust) {
        int[][] trustCount = new int[n + 1][2];
        for (int[] t : trust) {
            int iTrust = t[0];
            int trustMe = t[1];
            trustCount[iTrust][0] = trustCount[iTrust][0] + 1;
            trustCount[trustMe][1] = trustCount[trustMe][1] + 1;
         }
        for (int i = 1; i < trustCount.length; i++) {
            if (trustCount[i][0] == 0 && trustCount[i][1] == n - 1) {
                return i;
            }
        }
        return -1;
    }
}
