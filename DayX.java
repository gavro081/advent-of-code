import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

class Helper {}

class Part1 {
    public static long solve(ArrayList<String> inputs) {
        long ans = 0;
        return ans;
    }
}

class Part2 {
    public static long solve(ArrayList<String> inputs) {
        long ans = 0;
        return ans;
    }
}

public class DayX {
    public static void main(String[] args) throws FileNotFoundException {
        File file = new File("aoc_26/dayx/input.txt");
//        File file = new File("aoc_26/dayx/test-input.txt");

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
