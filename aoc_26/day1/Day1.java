package aoc_26.day1;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.*;

class Helper{}

class Part1 {
    public static long solve(ArrayList<String> inputs){
        Map<Integer, Integer> map = new HashMap<>();
        for (String line : inputs){
            map.merge(Integer.parseInt(line), 1, Integer::sum);
        }

        return map.entrySet().stream()
                .sorted(Map.Entry.<Integer, Integer>comparingByValue().reversed())
                .limit(3)
                .mapToLong(Map.Entry::getKey)
                .reduce(1, (a,b) -> a * b);
    }
}

class Part2 {
    public static long solve(ArrayList<String> inputs){
        Map<Integer, Integer> map = new HashMap<>();
        for (String line : inputs){
            map.merge(Integer.parseInt(line), 1, Integer::sum);
        }

        return map.entrySet().stream()
                .sorted(Map.Entry.comparingByValue())
                .limit(3)
                .mapToLong(Map.Entry::getKey)
                .reduce(1, (a,b) -> a * b);
    }
}

public class Day1 {
    public static void main(String[] args) throws FileNotFoundException {
        File file = new File("aoc_26/day1/input.txt");

        Scanner sc = new Scanner(file);

        ArrayList<String> inputs = new ArrayList<>();
        while (sc.hasNextLine()){
            inputs.add(sc.nextLine());
        }

        System.out.println("part1: " + Part1.solve(inputs));
        System.out.println("part2: " + Part2.solve(inputs));
    }
}

