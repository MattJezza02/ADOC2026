package Day8;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Answer {

    static String passwordSeed;
    static int passwordStart;
    static int passwordLength;


    static void main() {

        try {
            Scanner scanner = new Scanner(new File("src/Day8/Input.txt"));

            passwordSeed = scanner.nextLine().split(" ")[1];
            passwordStart = Integer.parseInt(scanner.nextLine().split(" ")[2]);
            passwordLength = Integer.parseInt(scanner.nextLine().split(" ")[2]);
        } catch (
                FileNotFoundException e) {
            throw new RuntimeException(e);
        }

        char[] seed = passwordSeed.toCharArray();
        List<Character> hashedSeed = new ArrayList<>();
        for (char c : seed){
            hashedSeed.add(c);
        }
        
        int n = 0;
        while(hashedSeed.size() < passwordStart+passwordLength){
            hashedSeed.addAll(hashedSeed.subList(n,n+n+1).reversed());
            n++;
        }
        System.out.println("PartOne: "+ hashedSeed.subList(passwordStart-1,passwordStart-1+passwordLength).toString().replaceAll(", ",""));
     
        //PartTwo//
        long offset = 100000000000000L;
        String part2 = "";
        
        for (long i =passwordStart+offset; i <passwordStart+passwordLength+offset; i++){
            long prev = i;
            do {
                prev = previousPos(prev);
            }
            while (prev > passwordSeed.length());
            part2= part2 + seed[Math.toIntExact(prev - 1)];
        }

        System.out.println("PartTwo: " + part2);
        
    }

    static long previousPos(long currentpos){
        long padding = passwordSeed.length();
        long addedLength = (long) Math.ceil((-1.0 + Math.sqrt(1.0 + 8.0 * (currentpos - padding))) / 2.0);
        long nT = (addedLength % 2 == 0) ? (addedLength / 2) * (addedLength + 1) : addedLength * ((addedLength + 1) / 2);
        long prevPos = addedLength;
        return prevPos+nT+padding-currentpos;
    }
    
}
