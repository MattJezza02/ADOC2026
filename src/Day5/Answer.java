package Day5;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.Scanner;
import java.util.Queue;

public class Answer {
    
    public interface button{
        
        int press(int input);
    }
    
    public static class numberButton implements button {
        
        int digit;

        public numberButton(int digit) {
            this.digit = digit;
        }

        @Override
        public int press(int input) {
            return input*10 + digit;
        }

        @Override
        public String toString() {
            return "[" + digit + "]";
        }
        
    }

    public static class multiplyButton implements button {

        int digit;

        public multiplyButton(int digit) {
            this.digit = digit;
        }

        @Override
        public int press(int input) {
            return input*digit;
        }

        @Override
        public String toString() {
            return "[*" + digit + "]";
        }
    }

    public static class divideButton implements button {

        int digit;

        public divideButton(int digit) {
            this.digit = digit;
        }

        @Override
        public int press(int input) {
            return input/digit;
        }

        @Override
        public String toString() {
            return "[/" + digit + "]";
        }
    }

    public static class decimalToOctalButton implements button {

        @Override
        public int press(int input) {
            return Integer.parseInt(Integer.toOctalString(input));
        }

        @Override
        public String toString() {
            return "[oct]";
        }
    }
    
    public static class replaceButton implements button{

        Character from;
        Character to;

        public replaceButton(Character from, Character to) {
            this.from = from;
            this.to = to;
        }

        @Override
        public int press(int input) {
            List<Character> asList = new ArrayList<>();
            for (char character : String.valueOf(input).toCharArray()) {
                asList.add(character);
            }

            for (int i = 0; i < asList.size(); i++) {
                if (asList.get(i) == from) {
                    asList.set(i, to);
                }
            }

            StringBuilder result = new StringBuilder();
            for (Character character : asList) {
                result.append(character);
            }
            return Integer.parseInt(result.toString());
        }

        @Override
        public String toString() {
            return "[" + from + "->" + to + "]";
        }
    }
    
    public static class BackButton implements button{

        @Override
        public int press(int input) {
            return input/10;
        }

        @Override
        public String toString() {
            return "[bksp]";
        }
    }

    static button buttonFromCode(String code) {
        String value = code.substring(1, code.length() - 1);
        if (value.matches("\\d")) {
            return new numberButton(Integer.parseInt(value));
        }
        if (value.matches("\\*\\d")) {
            return new multiplyButton(Integer.parseInt(value.substring(1)));
        }
        if (value.matches("/\\d")) {
            return new divideButton(Integer.parseInt(value.substring(1)));
        }
        if (value.equals("oct")) {
            return new decimalToOctalButton();
        }
        if (value.matches("\\d->\\d")) {
            return new replaceButton(value.charAt(0), value.charAt(3));
        }
        if (value.equals("bksp")) {
            return new BackButton();
        }

        throw new IllegalArgumentException("Unknown button code: " + code);
    }

    private static int sumReachableInThreePresses(List<button> buttons) {
        Set<Integer> reachable = new HashSet<>();
        Set<Integer> current = new HashSet<>();
        reachable.add(0);
        current.add(0);
        for (int presses = 0; presses < 3; presses++) {
            Set<Integer> next = new HashSet<>();
            for (int screen : current) {
                for (button availableButton : buttons) {
                    next.add(availableButton.press(screen));
                }
            }
            reachable.addAll(next);
            current = next;
        }
        return reachable.stream().mapToInt(Integer::intValue).sum();
    }

    private static int sumAllReachable(List<button> buttons) {
        boolean[] reachable = new boolean[10_000];
        Queue<Integer> pending = new ArrayDeque<>();
        reachable[0] = true;
        pending.add(0);
        while (!pending.isEmpty()) {
            int screen = pending.remove();
            for (button availableButton : buttons) {
                int result = availableButton.press(screen);
                int nextScreen = result > 9_999 ? screen : result;
                if (!reachable[nextScreen]) {
                    reachable[nextScreen] = true;
                    pending.add(nextScreen);
                }
            }
        }

        int total = 0;
        for (int value = 0; value < reachable.length; value++) {
            if (reachable[value]) {
                total += value;
            }
        }
        return total;
    }

    public static void main(String[] args) {

        List<button> microWave = new ArrayList<>();
        
        try (Scanner scanner = new Scanner(new File("src/Day5/Input.txt"))) {
            while (scanner.hasNext()){
                microWave.add(buttonFromCode(scanner.next()));
            }
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }

        System.out.println("Part One: " + sumReachableInThreePresses(microWave));
        System.out.println("Part Two: " + sumAllReachable(microWave));
    }
    
}
