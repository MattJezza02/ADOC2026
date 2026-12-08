package Day7;

import java.io.File;
import java.io.FileNotFoundException;
import java.sql.Array;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Scanner;

public class Answer {
    
    public interface instruction{
        
        public int[] getPosition();
    }
    
    public static class isAt implements instruction{
        
        int[] position;

        public isAt(int[] position) {
            this.position = position;
        }

        @Override
        public int[] getPosition() {
            return position;
        }
    }
    
    public static class isBetwen implements instruction{

        String positionA;
        String positionB;

        public isBetwen(String positionA, String positionB) {
            this.positionA = positionA;
            this.positionB = positionB;
        }

        @Override
        public int[] getPosition() {
            int[] vectorA = instructions.get(positionA).getPosition();
            int[] vectorB = instructions.get(positionB).getPosition();
            return new int[]{(vectorA[0]+vectorB[0])/2,(vectorA[1]+vectorB[1])/2};
        }
    } 
    
    public static class isFrom implements instruction{

        public isFrom(String pos, int[] vector) {
            this.pos = pos;
            this.vector = vector;
        }

        String pos;
        int[] vector;

        @Override
        public int[] getPosition() {
            int[] oldPos = instructions.get(pos).getPosition();
            return new int[]{oldPos[0] + vector[0], oldPos[1] + vector[1]};
        }
    }
    
    static HashMap<String, instruction> instructions = new HashMap<>();

    static void main() {

        try {
            Scanner scanner = new Scanner(new File("src/Day7/Input.txt"));

            while (scanner.hasNextLine()) {
                String[] inputLine = scanner.nextLine().split(" ");

                String[] coords;
                int[] intCords;

                switch (inputLine[2]){
                    case "at":
                        coords = inputLine[3].split(",");
                        intCords = new int[]{Integer.parseInt(coords[0]), Integer.parseInt(coords[1])};
                        instructions.put(inputLine[0],new isAt(intCords));
                        break;
                    case "between":
                        instructions.put(inputLine[0],new isBetwen(inputLine[3],inputLine[5]));
                        break;
                    default:
                        coords = inputLine[2].split(",");
                        intCords = new int[]{Integer.parseInt(coords[0]), Integer.parseInt(coords[1])};
                        instructions.put(inputLine[0], new isFrom(inputLine[4],intCords));
                        break;
                }
            }
            
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }

        int[] partone = instructions.get("SHOVEL").getPosition();
        System.out.println("PartOne: "+ partone[0]+","+partone[1]);
        int[] partTwo = instructions.get("X").getPosition();
        System.out.println("PartOne: "+ partTwo[0]+","+partTwo[1]);
        
    }
    
}
