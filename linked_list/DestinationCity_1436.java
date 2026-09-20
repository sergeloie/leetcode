package linked_list;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class DestinationCity_1436 {
    public String destCity(List<List<String>> paths) {
        Set<String> start = new HashSet<>();
        Set<String> end = new HashSet<>();
        for (List<String> path : paths) {
            start.add(path.getFirst());
            end.add(path.getLast());
        }
        for (String e : end) {
            if (!start.contains(e)) {
                return e;
            }
        }
        return "";
    }
}
