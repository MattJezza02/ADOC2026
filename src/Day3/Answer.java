package Day3;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Scanner;
import java.util.Set;

public class Answer {
    
    
    static List<char[]> trees = new ArrayList<>();
    
    public static void setup(){
        try {
            Scanner scanner = new Scanner(new File("src/Day3/Input.txt"));
            
            while (scanner.hasNext()){
                char[] line = scanner.nextLine().toCharArray();
                trees.add(line);
            }
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
        
    }

    static void main() {
        setup();

        int squareCount = 0;
        for (int y = 0; y < trees.size(); y++) {
            for (int x = 0; x < trees.getFirst().length - 1; x++) {
                if (trees.get(y)[x] == '#') {
                    for (int x2 = x + 1; x2 < trees.getFirst().length; x2++) {
                        if (trees.get(y)[x2] == '#') {
                            int diff = x2 - x;
                            int ychord = y + diff;
                            if (ychord <= trees.size() - 1 && trees.get(ychord)[x] == '#' && trees.get(ychord)[x2] == '#') {
                                squareCount++;
                            }
                        }
                    }
                }
            }
        }

        System.out.println("Part One: " + squareCount);

        int partTwoCount = 0;
        Set<String> countedSquares = new HashSet<>();
        for (int y = 0; y < trees.size(); y++) {
            for (int x = 0; x < trees.getFirst().length; x++) {
                if (trees.get(y)[x] == '#') {
                    for (int y2 = 0; y2 < trees.size(); y2++) {
                        for (int x2 = 0; x2 < trees.getFirst().length; x2++) {
                            if (trees.get(y2)[x2] == '#' && (x2 != x || y2 != y)) {
                                int flatVec = x2 - x;
                                int angleVec = y2 - y;
                                int[][] perpendiculars = {
                                    {-angleVec, flatVec},
                                    {angleVec, -flatVec}
                                };

                                for (int[] perpendicular : perpendiculars) {
                                    int thirdX = x + perpendicular[0];
                                    int thirdY = y + perpendicular[1];
                                    int fourthX = x2 + perpendicular[0];
                                    int fourthY = y2 + perpendicular[1];

                                    if (isTree(thirdX, thirdY) && isTree(fourthX, fourthY)) {
                                        int[] corners = {
                                            y * trees.getFirst().length + x,
                                            y2 * trees.getFirst().length + x2,
                                            thirdY * trees.getFirst().length + thirdX,
                                            fourthY * trees.getFirst().length + fourthX
                                        };
                                        java.util.Arrays.sort(corners);
                                        String key = java.util.Arrays.toString(corners);
                                        if (countedSquares.add(key)) {
                                            partTwoCount++;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        System.out.println("Part Two: " + partTwoCount);
    }

    static boolean isTree(int x, int y) {
        return y >= 0 && y < trees.size()
            && x >= 0 && x < trees.getFirst().length
            && trees.get(y)[x] == '#';
    }
}
