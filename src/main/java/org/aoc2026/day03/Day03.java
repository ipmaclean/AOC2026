package org.aoc2026.day03;

import org.aoc2026.utils.PointLong;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashSet;
import java.util.List;

public class Day03 {

    private static final String INPUT_FILE_NAME = "day03/input.txt";

    private Day03() {
        throw new IllegalStateException("Utility class");
    }

    public static void solve() throws IOException {
        solvePartOne();
        solvePartTwo();
    }

    private static HashSet<PointLong> getInput() throws IOException {
        InputStream inputStream = Day03.class.getClassLoader().getResourceAsStream(INPUT_FILE_NAME);
        HashSet<PointLong> input = new HashSet<>();
        long row = 0;

        assert inputStream != null;
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream))) {
            String line;
            while ((line = reader.readLine()) != null) {
                long column = 0;
                for (char character : line.toCharArray()) {
                    if (character == '#') {
                        input.add(new PointLong(column, row));
                    }
                    column++;
                }
                row++;
            }
        }
        return input;
    }

    private static void solvePartOne() throws IOException {
        HashSet<PointLong> input = getInput();
        long solution =  0;
        for (PointLong tree : input) {
            solution += countSquaresDownRight(tree, input);
        }

        System.out.printf("The solution to part one is %s.%n", solution);
    }

    private static long countSquaresDownRight(PointLong topLeftTree, HashSet<PointLong> input) {
        long count = 0;
        List<PointLong> topRightTrees = input.stream().filter(tree -> tree.x() > topLeftTree.x() && tree.y() == topLeftTree.y()).toList();
        for (PointLong topRightTree : topRightTrees) {
            if (input.contains(new PointLong(topLeftTree.x(), topLeftTree.y() + topRightTree.x() - topLeftTree.x())) && input.contains(new PointLong(topRightTree.x(), topRightTree.y() + topRightTree.x() - topLeftTree.x()))) {
                count++;
            }
        }
        return count;
    }

    private static void solvePartTwo() throws IOException {
        HashSet<PointLong> input = getInput();
        long solution =  0;

        System.out.printf("The solution to part two is %s.%n", solution);
    }
}
