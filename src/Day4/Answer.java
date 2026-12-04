package Day4;

import java.io.File;
import java.io.FileNotFoundException;
import java.lang.classfile.instruction.CharacterRange;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Answer {

    static List<List<Character>> codes = new ArrayList<>();
    
    public static void setup(){
        try {
            Scanner scanner = new Scanner(new File("src/Day4/Input.txt"));

            while (scanner.hasNext()){
                List<Character> line = new ArrayList<>();
                for (char character : scanner.nextLine().toCharArray()) {
                    line.add(character);
                }
                codes.add(line);
            }
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
    }
    
    public static int printCode(List<Character> code){
        int best = code.size();
        int present = Math.toIntExact(code.stream().distinct().filter(i -> !i.equals('?')) .count());
        if (present<2){
            return 1;
        }
        for (int width = present; width < code.size(); width++){
            List<Character> segment = new ArrayList<>(code.subList(0,width));
            boolean matches = true;
            for (int i = 0; i < code.size(); i++){
                if (!code.get(i).equals(segment.get(i % segment.size())) && !code.get(i).equals('?')){
                    if(segment.get(i % segment.size()).equals('?')){
                        segment.set(i % segment.size(),code.get(i));
                    }
                    else {
                        matches = false;
                        break;
                    }
                }
            }
            if (matches){
                return width;
            }
        }
        return best;
    }

    static void main() {
        setup();
        
        int instructions = 0;
        for(List<Character> code : codes){
            instructions += printCode(code);
        }
        System.out.println("Part One: " + instructions);
        
        List<Character> longCode = new ArrayList<>();
        for(List<Character> list : codes){
            longCode.addAll(list);
        }

        System.out.println("Part Two: " + printCode(longCode));
        
    }
    
}
