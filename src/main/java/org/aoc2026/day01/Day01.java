package org.aoc2026.day01;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Day01 {

    private static final String INPUT_FILE_NAME = "day01/input.txt";

    private Day01() {
        throw new IllegalStateException("Utility class");
    }

    public static void solve() throws IOException {
        solvePartOne();
        solvePartTwo();
    }

    private static List<Long> getIds() throws IOException {
        InputStream inputStream = Day01.class.getClassLoader().getResourceAsStream(INPUT_FILE_NAME);
        List<Long> ids = new ArrayList<>();

        assert inputStream != null;
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream))) {
            String line;
            while ((line = reader.readLine()) != null) {
                ids.add(Long.parseLong(line));
            }
        }
        return ids;
    }

    private static void solvePartOne() throws IOException {
        List<Long> ids = getIds();

        long solution = ids.stream()
                .collect(Collectors.groupingBy(x -> x))
                .entrySet().stream()
                .sorted(Comparator.comparingInt(
                        (Map.Entry<Long, List<Long>> entry) -> entry.getValue().size()
                ).reversed())
                .limit(3)
                .mapToLong(Map.Entry::getKey)
                .reduce(1, (a, b) -> a * b);
        System.out.printf("The solution to part one is %s.%n", solution);
    }

    private static void solvePartTwo() throws IOException {
        List<Long> ids = getIds();

        long solution = ids.stream()
                .collect(Collectors.groupingBy(x -> x))
                .entrySet().stream()
                .sorted(Map.Entry.comparingByValue(Comparator.comparing(List::size)))
                .limit(3)
                .mapToLong(Map.Entry::getKey)
                .reduce(1, (a, b) -> a * b);
        System.out.printf("The solution to part two is %s.%n", solution);
    }
}
