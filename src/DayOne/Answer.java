package DayOne;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.*;

public class Answer {
    
    static Scanner scanner;

    static {
        try {
            scanner = new Scanner(new File("src/DayOne/Input.txt"));
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    static Map<Integer, Integer> tally = new HashMap<>();

    static void main() {
    while(scanner.hasNext()) {

        Integer input = Integer.parseInt(scanner.next());

        if (tally.containsKey(input)) {
            tally.put(input, tally.get(input) + 1);
        } else {
            tally.put(input, 1);
        }

    }

        List<Integer> partOneList = tally.entrySet().stream()
                .sorted(Comparator.comparing(Map.Entry::getValue, Comparator.reverseOrder()))
                .map(Map.Entry::getKey)
                .toList();

        List<Integer> partTwoList = partOneList.reversed();
        
        System.out.println("Part One: " + partOneList.get(0)*partOneList.get(1)*partOneList.get(2));
        System.out.println("Part Two: " + partTwoList.get(0)*partTwoList.get(1)*partTwoList.get(2));
        
    }
}
