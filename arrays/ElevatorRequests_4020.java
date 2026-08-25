package arrays;

public class ElevatorRequests_4020 {
    public int elevatorRequests(int n, int[] requests) {
        int count = requests[0];
        for (int i = 1; i < requests.length; i++) {
            count += Math.abs(requests[i] - requests[i - 1]);
        }
        return count;
    }
}
