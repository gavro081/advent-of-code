package aoc_26.day4;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

class Helper {
    public static long helper(long ans, String line) {
        for (int i = 1; i <= line.length(); i++) {
            char[] seq = line.substring(0, i).toCharArray();
            boolean p = true;
            for (int j = i; j < line.length(); j++) {
                int idx = j % seq.length;
                if (seq[idx] == '?') {
                    seq[idx] = line.charAt(j);
                }
                if (line.charAt(j) != seq[idx] && line.charAt(j) != '?') {
                    p = false;
                    break;
                }
            }
            if (p) {
                ans += i;
                break;
            }
        }
        return ans;
    }
}

class Part1 {
    public static long solve(ArrayList<String> inputs) {
        long ans = 0;
        for (String line : inputs) {
            ans = Helper.helper(ans, line);
        }
        return ans;
    }


}

class Part2 {
    public static long solve(ArrayList<String> inputs) {
        long ans = 0;
        var sb = new StringBuilder();
        for (String line : inputs) {
            sb.append(line);
        }
        String line = sb.toString();

        ans = Helper.helper(ans, line);
        return ans;
    }
}

public class Day4 {
    public static void main(String[] args) throws FileNotFoundException {
        File file = new File("aoc_26/day4/input.txt");
//        File file = new File("aoc_26/day4/test-input.txt");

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
