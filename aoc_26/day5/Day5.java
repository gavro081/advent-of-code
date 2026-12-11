package aoc_26.day5;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.*;

class Helper {
    private static boolean isNumber(String s) {
        return s.chars().allMatch(Character::isDigit);
    }

    public static String apply(String origin, String command){
        if (isNumber(command)) {
            return String.valueOf(Long.parseLong(origin + command));
        }

        if (command.startsWith("*")){
            long mult = Long.parseLong(command.substring(1));
            return String.valueOf(Long.parseLong(origin) * mult);
        }

        if (command.startsWith("/")){
            long div = Long.parseLong(command.substring(1));
            return String.valueOf(Long.parseLong(origin) / div);
        }

        if (command.contains("->")){
            String []parts = command.split("->");
            return String.valueOf(Long.parseLong(origin.replace(parts[0], parts[1])));
        }

        if (command.equals("oct")){
            return String.valueOf(Long.parseLong(Long.toOctalString(Long.parseLong(origin))));
        }

        if (command.equals("bksp")){
            long n = Long.parseLong(origin);
            return String.valueOf(n/10);
        }

        throw new IllegalArgumentException(command);
    }


}

class Part1 {
    public static long solve(ArrayList<String> inputs) {
        long ans = 0;
        List<String> buttons = new ArrayList<>();
        for (String cmd : inputs.getFirst().trim().split("\\s+")) {
            buttons.add(cmd.substring(1, cmd.length() - 1));
        }

        Set<String> seen = new HashSet<>();
        seen.add("0");
        List<String> frontier = List.of("0");

        for (int step = 0; step < 3; step++) {
            List<String> next = new ArrayList<>();
            for (String value : frontier) {
                for (String button : buttons) {
                    String result = Helper.apply(value, button);
                    if (seen.add(result)) {
                        next.add(result);
                    }
                }
            }
            frontier = next;
        }

        long sum = 0;
        for (String v : seen) {
            sum += Long.parseLong(v);
        }
        return sum;
    }
}

class Part2 {
    public static long solve(ArrayList<String> inputs) {
        long ans = 0;
        List<String> buttons = new ArrayList<>();
        for (String cmd : inputs.getFirst().trim().split("\\s+")) {
            buttons.add(cmd.substring(1, cmd.length() - 1));
        }

        Set<String> seen = new HashSet<>();
        seen.add("0");
        List<String> frontier = List.of("0");

//        for (int step = 0; step < 3; step++) {
        while (!frontier.isEmpty()){
            List<String> next = new ArrayList<>();
            for (String value : frontier) {
                for (String button : buttons) {
                    String result = Helper.apply(value, button);
                    if (result.length() <= 4 && seen.add(result)) {
                        next.add(result);
                    }
                }
            }
            frontier = next;
        }

        long sum = 0;
        for (String v : seen) {
            sum += Long.parseLong(v);
        }
        return sum;
    }
}

public class Day5 {
    public static void main(String[] args) throws FileNotFoundException {
        File file = new File("aoc_26/day5/input.txt");
//        File file = new File("aoc_26/day5/test-input.txt");

        Scanner sc = new Scanner(file);

        ArrayList<String> inputs = new ArrayList<>();
        while (sc.hasNextLine()) {
            inputs.add(sc.nextLine());
        }

        long t0 = System.nanoTime();
        long p1 = Part1.solve(inputs);
        long t1 = System.nanoTime();
        long p2 = Part2.solve(inputs);
        long t2 = System.nanoTime();

        System.out.printf("part1: %d (%.2f ms)%n", p1, (t1 - t0) / 1e6);
        System.out.printf("part2: %d (%.2f ms)%n", p2, (t2 - t1) / 1e6);
    }
}
