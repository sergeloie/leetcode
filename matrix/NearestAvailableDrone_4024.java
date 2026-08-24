package matrix;

public class NearestAvailableDrone_4024 {
    public int nearestDrone(int[][] drones, int[] target) {
        int x2 = target[0];
        int y2 = target[1];
        int result = -1;
        int minDistance = Integer.MAX_VALUE;
        for (int i = 0; i < drones.length; i++) {
            int x1 = drones[i][0];
            int y1 = drones[i][1];
            int range = drones[i][2];
            int manhattanDistance = Math.abs(x1 - x2) + Math.abs(y1 - y2);
            if (manhattanDistance <= range && manhattanDistance < minDistance) {
                result = i;
                minDistance = manhattanDistance;
            }
        }
        return result;
    }
}
