package strings;

import java.util.ArrayList;
import java.util.List;

public class OccurrencesAfterBigram_1078 {
    public String[] findOcurrences(String text, String first, String second) {
        String[] strings = text.split(" ");
        List<String> result = new ArrayList<>();
        for (int i = 0; i <= strings.length - 3; i++) {
            if (first.equals(strings[i]) &&  second.equals(strings[i+1])) {
                result.add(strings[i+2]);
            }
        }
        return result.toArray(new String[0]);
    }
}
