package org.aoc2026.day11;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Day11 {

    private static final String INPUT_FILE_NAME = "day11/input.txt";

    private Day11() {
        throw new IllegalStateException("Utility class");
    }

    public static void solve() throws IOException {
        solvePartOne();
        solvePartTwo();
    }

    private static List<String> getInput() throws IOException {
        InputStream inputStream = Day11.class.getClassLoader().getResourceAsStream(INPUT_FILE_NAME);
        List<String> input = new ArrayList<>();

        assert inputStream != null;
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream))) {
            String line;
            while ((line = reader.readLine()) != null) {
                input.add(line);
            }
        }
        return input;
    }

    private static void solvePartOne() throws IOException {
        List<String> input = getInput();
        long acc = 2026;

        Pattern numberPattern = Pattern.compile("-?(\\d+)");
        for (String instruction : input) {
            Matcher numberMatcher = numberPattern.matcher(instruction);
            List<Long> numbers = new ArrayList<>();
            while (numberMatcher.find()) {
                numbers.add(Long.parseLong(numberMatcher.group()));
            }
            if (numbers.size() == 2 &&
                    (instruction.contains(">") && acc <= numbers.get(1)) ||
                            (instruction.contains("<") && acc >= numbers.get(1))
            ) {
                continue;
            }
            if (instruction.contains("- acc")) {
                acc = numbers.getFirst() - acc;
            } else {
                acc += numbers.getFirst();
            }
        }

        System.out.printf("The solution to part one is %s.%n", acc);
    }

    private static void solvePartTwo() throws IOException {
        List<String> input = getInput();
        long solution = 0;

        System.out.printf("The solution to part two is %s.%n", solution);
    }
}
