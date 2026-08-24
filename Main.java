import arrays.NRepeatedElementinSize2NArray_961;
import hashmap.LemonadeChange_860;
import matrix.NearestAvailableDrone_4024;
import strings.ThousandSeparator_1556;

import java.io.IOException;

public class Main {
    public static void main(String[] args) throws IOException {
        var klass = new NearestAvailableDrone_4024();
        int[][] drones = new int[][]{{2,9,3},{-25,0,15}};
        int[] target = new int[]{-25,-15};
        System.out.println(klass.nearestDrone(drones, target));
    }
}


