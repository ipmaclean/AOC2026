package org.aoc2026.day02;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.EnumMap;
import java.util.Map;

import static org.aoc2026.utils.Utils.modulo;

public class Day02 {

    private static final String INPUT_FILE_NAME = "day02/input.txt";

    private Day02() {
        throw new IllegalStateException("Utility class");
    }

    public static void solve() throws IOException {
        solvePartOne();
        solvePartTwo();
    }

    private static String getInput() throws IOException {
        InputStream inputStream = Day02.class.getClassLoader().getResourceAsStream(INPUT_FILE_NAME);
        String input = "";

        assert inputStream != null;
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream))) {
            String line;
            while ((line = reader.readLine()) != null) {
                input = line;
            }
        }
        if (input.isEmpty()) {
            throw new IllegalArgumentException("Empty input");
        }
        return input;
    }

    private static void solvePartOne() throws IOException {
        String input = getInput();
        long solution =  0;
        Colour currentColour = Colour.RED;

        for (char colour : input.toCharArray()) {
            Colour nextColour = Colour.valueOfLabel(colour);
            int difference = nextColour.ordinal() - currentColour.ordinal();
            long distance = difference <= 0 ? difference + Colour.values().length : difference;
            solution += distance;
            currentColour = nextColour;
        }

        System.out.printf("The solution to part one is %s.%n", solution);
    }

    private static void solvePartTwo() throws IOException {
        Map<Colour, Long> colourCounts = new EnumMap<>(Colour.class);
        String input = getInput();

        for (char colourLabel : input.toCharArray()) {
            Colour colour = Colour.valueOfLabel(colourLabel);
            colourCounts.putIfAbsent(colour, 0L);
            colourCounts.merge(colour, 1L, Long::sum);
        }

        long solution =  0;
        Colour currentColour = Colour.RED;
        while (colourCounts.values().stream().mapToLong(x -> x).sum() > 0) {
            if (colourCounts.containsKey(currentColour) && colourCounts.get(currentColour) > 0) {
                solution += Colour.values().length * colourCounts.get(currentColour);
                colourCounts.put(currentColour, 0L);
                continue;
            }
            for (int i = 1; i < Colour.values().length - 1; i++) {
                Colour nextColour = Colour.values()[(int) modulo((long) currentColour.ordinal() - i, Colour.values().length)];
                if (colourCounts.containsKey(nextColour) && colourCounts.get(nextColour) > 0) {
                    colourCounts.merge(nextColour, -1L, Long::sum);
                    solution += Colour.values().length - i;
                    currentColour = nextColour;
                    break;
                }
            }
        }

        System.out.printf("The solution to part two is %s.%n", solution);
    }
}
