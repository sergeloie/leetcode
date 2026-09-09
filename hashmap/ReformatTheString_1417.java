package hashmap;

import java.util.ArrayList;
import java.util.List;

public class ReformatTheString_1417 {
    public String reformat(String s) {
        List<Character> letters = new ArrayList<>();
        List<Character> numbers = new ArrayList<>();
        for (int i = 0; i < s.length(); i++) {
            Character character = s.charAt(i);
            if (Character.isDigit(character)) {
                numbers.add(character);
            } else {
                letters.add(character);
            }
        }
        if (Math.abs(letters.size() - numbers.size()) > 1) {
            return "";
        }

        return combine(letters, numbers);
    }

    private String combine(List<Character> list1, List<Character> list2) {
        StringBuilder stringBuilder = new StringBuilder();

        List<Character> bigger = list1.size() >= list2.size() ? list1 : list2;
        List<Character> smaller = list1.size() < list2.size() ? list1 : list2;

        for (int i = 0; i < smaller.size(); i++) {
            stringBuilder.append(bigger.get(i)).append(smaller.get(i));
        }
        if (bigger.size() > smaller.size()) {
            stringBuilder.append(bigger.getLast());
        }
        return stringBuilder.toString();
    }
}
