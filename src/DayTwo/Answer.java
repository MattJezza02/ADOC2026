package DayTwo;


import java.io.File;
import java.io.FileNotFoundException;
import java.util.HashMap;
import java.util.Scanner;

public class Answer {

    static Scanner scanner;
    static char[] partOneInput;
    
    //roygbv
    static HashMap<Character, Integer> positionMap = new HashMap<Character, Integer>();

    static {
        positionMap.put('r', 1);
        positionMap.put('o', 2);
        positionMap.put('y', 3);
        positionMap.put('g', 4);
        positionMap.put('b', 5);
        positionMap.put('v', 6);

        try {
            scanner = new Scanner(new File("src/DayTwo/Input.txt"));
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
        
        partOneInput = scanner.next().toCharArray();
    }   
    
    static int partOneCurrent = 1;
    static int partOneCount = 0;

    static void main() {
        
        for(char character : partOneInput){
            int partOneDistance = positionMap.get(character) - partOneCurrent;
            if (partOneDistance<=0){
                partOneDistance += 6;
            }
            partOneCount += partOneDistance;
            partOneCurrent = positionMap.get(character);
            
        }

        System.out.println("Part One: " + partOneCount);
        
        int partTwoCount = (partOneInput.length - 5)*6+25;
        System.out.println("Part Two: " + partTwoCount);
        
    }
}
