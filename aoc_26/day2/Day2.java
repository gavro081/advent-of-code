package aoc_26.day2;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.*;

class Helper {}

class Part1 {
    public static long solve(ArrayList<String> inputs) {
        long ans = 0;
        String input = inputs.getFirst();
        var colors = List.of('r', 'o', 'y', 'g', 'b', 'v');
        int idx_last = 1;
        for (char c : input.toCharArray()) {
            int idx_c = colors.indexOf(c) + 1;
            if (idx_c > idx_last) {
                ans += idx_c - idx_last;
                idx_last = idx_c;
            } else if (idx_c == idx_last) {
                ans += 6;
            } else {
                ans += 7 - idx_last;
                ans += idx_c - 1;
                idx_last = idx_c;
            }
        }

        return ans;
    }
}

class Part2 {
    public static String helper(String input) {
        var order = List.of('r', 'v', 'b', 'g', 'y', 'o');
        StringBuilder out = new StringBuilder();
        input.chars()
                .mapToObj(c -> (char) c)
                .sorted(Comparator.comparingInt(order::indexOf))
                .forEach(out::append);
        return out.toString();
    }

    public static long solve(ArrayList<String> inputs) {
        long ans = 0;
        String input = helper(inputs.getFirst());
        var colors = List.of('r', 'o', 'y', 'g', 'b', 'v');
        int idx_last = 1;
        for (char c : input.toCharArray()) {
            int idx_c = colors.indexOf(c) + 1;
            if (idx_c > idx_last) {
                ans += idx_c - idx_last;
                idx_last = idx_c;
            } else if (idx_c == idx_last) {
                ans += 6;
            } else {
                ans += 7 - idx_last;
                ans += idx_c - 1;
                idx_last = idx_c;
            }
        }

        return ans;
    }
}

public class Day2 {
    public static void main(String[] args) throws FileNotFoundException {
        File file = new File("aoc_26/day2/input.txt");

        Scanner sc = new Scanner(file);

        ArrayList<String> inputs = new ArrayList<>();
        while (sc.hasNextLine()){
            inputs.add(sc.nextLine());
        }

        System.out.println("part1: " + Part1.solve(inputs));
        System.out.println("part2: " + Part2.solve(inputs));
    }
}
