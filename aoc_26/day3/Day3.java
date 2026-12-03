package aoc_26.day3;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

class Helper {}

class Part1 {
    public static long solve(ArrayList<String> inputs) {
        long ans = 0;
        int n = inputs.getFirst().length();
        boolean[][] grid = new boolean[n][n];
        for (int i = 0; i < inputs.size(); i++) {
            for (int j = 0; j < inputs.get(i).length(); j++) {
                grid[i][j] = inputs.get(i).charAt(j) == '#';
            }
        }

        for (int i = 0; i < inputs.size(); i++) {
            boolean[] row = grid[i];
            var list = new ArrayList<Integer>();
            for (int j = 0; j < row.length; j++) {
                if (row[j]){
                    list.add(j);
                }
            }

            for (int j = 0; j < list.size(); j++) {
                for (int k = j+1; k < list.size(); k++) {
                    int diff = list.get(k) - list.get(j);
                    if (i + diff >= n) break;
                    if (grid[i+diff][list.get(j)] && grid[i+diff][list.get(k)]) {
                        ans++;
                    }
                }
            }
        }


        return ans;
    }
}

class Part2 {
    public static long solve(ArrayList<String> inputs) {
        long ans = 0;
        int rows = inputs.size();
        int cols = inputs.getFirst().length();
        boolean[][] grid = new boolean[rows][cols];
        var trees = new ArrayList<int[]>();
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (inputs.get(i).charAt(j) == '#') {
                    grid[i][j] = true;
                    trees.add(new int[]{i, j});
                }
            }
        }

        for (int[] p : trees) {
            for (int[] q : trees) {
                int diff_row = q[0] - p[0];
                int diff_col = q[1] - p[1];
                if (diff_col <= 0 || diff_row < 0) continue;

                int r3 = p[0] + diff_col;
                int r4 = q[0] + diff_col;
                int c3 = p[1] - diff_row;
                int c4 = q[1] - diff_row;
                if (r3 < 0 || r3 >= rows || c3 < 0 || c3 >= cols) continue;
                if (r4 < 0 || r4 >= rows || c4 < 0 || c4 >= cols) continue;
                if (grid[r3][c3] && grid[r4][c4]) ans++;
            }
        }
        return ans;
    }
}

public class Day3 {
    public static void main(String[] args) throws FileNotFoundException {
        File file = new File("aoc_26/day3/input.txt");
//        File file = new File("aoc_26/day3/test-input.txt");

        Scanner sc = new Scanner(file);

        ArrayList<String> inputs = new ArrayList<>();
        while (sc.hasNextLine()){
            inputs.add(sc.nextLine());
        }

        System.out.println("part1: " + Part1.solve(inputs));
        System.out.println("part2: " + Part2.solve(inputs));
    }
}
