package org.aoc2026.day03;

import org.aoc2026.utils.PointLong;
import org.aoc2026.utils.tuple.Tuple2;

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

    private static Tuple2<HashSet<PointLong>, PointLong> getInput() throws IOException {
        InputStream inputStream = Day03.class.getClassLoader().getResourceAsStream(INPUT_FILE_NAME);
        HashSet<PointLong> input = new HashSet<>();
        PointLong max = new PointLong(-1, -1);
        long row = 0;

        assert inputStream != null;
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream))) {
            String line;
            while ((line = reader.readLine()) != null) {
                long column = 0;
                for (char character : line.toCharArray()) {
                    if (character == '#') {
                        PointLong tree = new PointLong(column, row);
                        input.add(tree);
                        max = tree;
                    }
                    column++;
                }
                row++;
            }
        }
        return new Tuple2<>(input, max);
    }

    private static void solvePartOne() throws IOException {
        Tuple2<HashSet<PointLong>, PointLong> input = getInput();
        long solution =  0;
        for (PointLong tree : input.x()) {
            solution += countSquaresFromTop(tree, input, true);
        }

        System.out.printf("The solution to part one is %s.%n", solution);
    }

    private static void solvePartTwo() throws IOException {
        Tuple2<HashSet<PointLong>, PointLong> input = getInput();
        long solution =  0;
        for (PointLong tree : input.x()) {
            solution += countSquaresFromTop(tree, input, false);
        }

        System.out.printf("The solution to part two is %s.%n", solution);
    }

    private static long countSquaresFromTop(PointLong topTree, Tuple2<HashSet<PointLong>, PointLong> input, boolean isPartOne) {
        HashSet<PointLong> trees = input.x();
        PointLong max = input.y();
        long count = 0;

        for (long skew = 0; skew <= (isPartOne ? 0 : max.y() - topTree.y()); skew++) {
            long finalSkew = skew;
            List<PointLong> rightTrees = trees.stream().filter(tree -> tree.x() > topTree.x() && tree.y() == topTree.y() + finalSkew).toList();
            for (PointLong rightTree : rightTrees) {
                if (trees.contains(new PointLong(topTree.x() - finalSkew, topTree.y() + rightTree.x() - topTree.x())) && trees.contains(new PointLong(rightTree.x() - finalSkew, rightTree.y() + rightTree.x() - topTree.x()))) {
                    count++;
                }
            }
        }
        return count;
    }
}
