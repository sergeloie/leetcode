package hashmap;

public class LemonadeChange_860 {

    public boolean lemonadeChange(int[] bills) {
        int[] coins = new int[3];
        for (int b: bills) {
            if (b == 5) {
                coins[0] += 5;
                continue;
            }
            if (b == 10) {
                if (coins[0] <= 0) {
                    return false;
                } else {
                    coins[0] -= 5;
                    coins[1] += 10;
                }
            } else if (b == 20) {
                coins[2] += 20;
                if (coins[0] <= 0 | coins[0] + coins[1] < 15) {
                    return false;
                }
                coins[0] -= 5;
                if (coins[1] > 0) {
                    coins[1] -= 10;
                } else {
                    coins[0] -= 10;
                }
            }
        }
        return true;
    }
}
