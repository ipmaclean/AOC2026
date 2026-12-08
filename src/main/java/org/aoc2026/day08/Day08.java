package org.aoc2026.day08;

import org.aoc2026.utils.tuple.Tuple3;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

public class Day08 {

    private static final String INPUT_FILE_NAME = "day08/input.txt";

    private Day08() {
        throw new IllegalStateException("Utility class");
    }

    public static void solve() throws IOException {
        solvePartOne();
        solvePartTwo();
    }

    private static Tuple3<String, Integer, Integer> getInput() throws IOException {
        InputStream inputStream = Day08.class.getClassLoader().getResourceAsStream(INPUT_FILE_NAME);
        String seed;
        int passwordStart;
        int passwordLength;

        assert inputStream != null;
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream))) {
            seed = reader.readLine().substring(6);
            passwordStart = Integer.parseInt(reader.readLine().substring(16));
            passwordLength = Integer.parseInt(reader.readLine().substring(17));
        }
        return new Tuple3<>(seed, passwordStart, passwordLength);
    }

    private static void solvePartOne() throws IOException {
        Tuple3<String, Integer, Integer> input = getInput();
        String seed = input.x();
        int passwordStart = input.y();
        int passwordLength = input.z();

        int counter = 0;
        String longSeed =  seed;
        while (longSeed.length() < passwordStart + passwordLength) {
            String extension = longSeed.substring(counter, ++counter * 2 - 1);
            StringBuilder sb = new StringBuilder(longSeed);
            sb.append(new StringBuilder(extension).reverse());
            longSeed = sb.toString();
        }

        System.out.printf("The solution to part one is %s.%n", longSeed.substring(passwordStart - 1, passwordStart - 1 + passwordLength));
    }

    private static void solvePartTwo() throws IOException {
        Tuple3<String, Integer, Integer> input = getInput();
        String seed = input.x();
        long passwordStart = 100_000_000_000_000L + (long) input.y();
        int passwordLength = input.z();

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < passwordLength; i++) {
            sb.append(findCharAtIndex(seed, passwordStart + i - 1));
        }

        System.out.printf("The solution to part two is %s.%n", sb);
    }

    private static char findCharAtIndex(String seed, long index) {
        long shiftedIndex = index - seed.length();
        if (shiftedIndex < 0) {
            return seed.charAt((int) index);
        }
        long withinStep = (long) (Math.floor(Math.sqrt(8.0 * shiftedIndex + 1) - 1) / 2);
        long firstIndexOfStep = (withinStep * (withinStep + 1)) / 2;
        return findCharAtIndex(seed, 2 * withinStep - (shiftedIndex - firstIndexOfStep));
    }
}
