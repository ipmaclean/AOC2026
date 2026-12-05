package org.aoc2026.day05;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Stream;

import static org.aoc2026.utils.Utils.findCombinationsOfSizeRWithRepeats;

public class Day05 {

    private static final String INPUT_FILE_NAME = "day05/input.txt";

    private Day05() {
        throw new IllegalStateException("Utility class");
    }

    public static void solve() throws IOException {
        solvePartOne();
        solvePartTwo();
    }

    private static List<String> getInput() throws IOException {
        InputStream inputStream = Day05.class.getClassLoader().getResourceAsStream(INPUT_FILE_NAME);
        List<String> input = new ArrayList<>();

        assert inputStream != null;
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream))) {
            String line;
            while ((line = reader.readLine()) != null) {
                input = (Arrays.stream(line.split("\\s")).toList());
            }
        }
        return input;
    }

    private static void solvePartOne() throws IOException {
        List<String> input = getInput();
        List<List<String>> groupsOfInstructions = new ArrayList<>();
        for (int i = 1; i <= 3; i++) {
            List<List<String>> combinationsOfSizeI = findCombinationsOfSizeRWithRepeats(input, i);
            groupsOfInstructions = Stream.concat(groupsOfInstructions.stream(), combinationsOfSizeI.stream()).toList();
        }
        Set<Long> solutions = new HashSet<>();
        for (List<String> instructions : groupsOfInstructions) {
            long innerSolution = 0;
            for (String instruction : instructions) {
                innerSolution = performInstruction(innerSolution, instruction);
            }
            solutions.add(innerSolution);
        }
        System.out.printf("The solution to part one is %s.%n", solutions.stream().mapToLong(x -> x).sum());
    }

    public static long performInstruction(long value, String instruction) {
        if (instruction.equals("[oct]")) {
            return Long.parseLong(Long.toString(value,8));
        }
        if (instruction.equals("[bksp]")) {
            if (Long.toString(value).length() == 1) {
                return 0;
            }
            return value / 10;
        }
        Pattern appendPattern = Pattern.compile("^\\[(\\d)]$");
        Matcher appendMatcher = appendPattern.matcher(instruction);
        if (appendMatcher.matches()) {
            String match = appendMatcher.group(1);
            if (value == 0) {
                return Long.parseLong(match);
            }
            return Long.parseLong(value + match);
        }
        Pattern multiplyPattern = Pattern.compile("^\\[\\*(\\d)]$");
        Matcher multiplyMatcher = multiplyPattern.matcher(instruction);
        if (multiplyMatcher.matches()) {
            String match = multiplyMatcher.group(1);
            return value * Long.parseLong(match);
        }
        Pattern dividePattern = Pattern.compile("^\\[/(\\d)]$");
        Matcher divideMatcher = dividePattern.matcher(instruction);
        if (divideMatcher.matches()) {
            String match = divideMatcher.group(1);
            return value / Long.parseLong(match);
        }
        Pattern changePattern = Pattern.compile("^\\[(\\d)->(\\d)]$");
        Matcher changeMatcher = changePattern.matcher(instruction);
        if (changeMatcher.matches()) {
            String match1 = changeMatcher.group(1);
            String match2 = changeMatcher.group(2);
            return Long.parseLong(Long.toString(value).replaceAll(match1, match2));
        }
        throw new IllegalArgumentException("Unexpected instruction");
    }

    private static void solvePartTwo() throws IOException {
        List<String> input = getInput();

        HashSet<Long> possibleNumbers = new HashSet<>();
        possibleNumbers.add(0L);
        Queue<Long> nextNumbers = new LinkedList<>();
        nextNumbers.add(0L);
        while (!nextNumbers.isEmpty()) {
            long nextNumber = nextNumbers.remove();
            for (String instruction : input) {
                long result = performInstruction(nextNumber, instruction);
                if (Long.toString(result).length() < 5 && !possibleNumbers.contains(result)) {
                    possibleNumbers.add(result);
                    nextNumbers.add(result);
                }
            }
        }

        System.out.printf("The solution to part two is %s.%n", possibleNumbers.stream().mapToLong(x -> x).sum());
    }
}
