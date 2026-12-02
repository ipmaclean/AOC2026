package org.aoc2026.day02;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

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
        int solution =  0;
        Colour currentColour = Colour.RED;

        for (char colour : input.toCharArray()) {
            Colour nextColour = switch (colour) {
                case 'r' -> Colour.RED;
                case 'o' -> Colour.ORANGE;
                case 'y' -> Colour.YELLOW;
                case 'g' -> Colour.GREEN;
                case 'b' -> Colour.BLUE;
                case 'v' -> Colour.VIOLET;
                default -> throw new IllegalArgumentException("Not a recognised colour");
            };
            int difference = nextColour.ordinal() - currentColour.ordinal();
            int distance = difference <= 0 ? difference + Colour.values().length : difference;
            solution += distance;
            currentColour = nextColour;
        }
        System.out.printf("The solution to part one is %s.%n", solution);
    }

    private static void solvePartTwo() throws IOException {
        System.out.printf("The solution to part two is %s.%n", 0);
    }
}
