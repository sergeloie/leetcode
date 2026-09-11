package array;

public class DistanceBetweenBusStops_1184 {
    public int distanceBetweenBusStops(int[] distance, int start, int destination) {
        return Math.min(countClockwise(distance, start, destination), countOtherwise(distance, start, destination));
    }


    public int countClockwise(int[] distance, int start, int destination) {
        if (start == destination) {
            return 0;
        }
        int count = 0;
        if (start < destination) {
            for (int i = start; i < destination; i++) {
                count += distance[i];
            }
        } else {
            for (int i = start; i < distance.length; i++) {
                count += distance[i];
            }
            for (int i = 0; i < destination; i++) {
                count += distance[i];
            }
        }
        return count;
    }

    public int countOtherwise(int[] distance, int start, int destination) {
        if (start == destination) {
            return 0;
        }
        int count = 0;
        if (start < destination) {
            for (int i = 0; i < start; i++) {
                count += distance[i];
            }
            for (int i = destination; i < distance.length; i++) {
                count += distance[i];
            }
        } else {
            for (int i = destination; i < start; i++) {
                count += distance[i];
            }
        }
        return count;
    }
}
