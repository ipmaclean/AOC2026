package org.aoc2026.day09;

import org.aoc2026.utils.PointLong;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Day09 {

    private static final String INPUT_FILE_NAME = "day09/input.txt";

    private static final PointLong LEFT_UNIT = new PointLong(-1,0);
    private static final PointLong RIGHT_UNIT = new PointLong(1,0);
    private static final PointLong UP_UNIT = new PointLong(0,-1);
    private static final PointLong DOWN_UNIT = new PointLong(0,1);

    private Day09() {
        throw new IllegalStateException("Utility class");
    }

    public static void solve() throws IOException {
        solvePartOne();
        solvePartTwo();
    }

    private static HashMap<PointLong, Character> getInput() throws IOException {
        InputStream inputStream = Day09.class.getClassLoader().getResourceAsStream(INPUT_FILE_NAME);
        HashMap<PointLong, Character> input = new HashMap<>();

        assert inputStream != null;
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream))) {
            String line;
            long yCoord = 0;
            while ((line = reader.readLine()) != null) {
                long xCoord = 0;
                for (char tile : line.toCharArray()) {
                    input.put(new PointLong(xCoord++, yCoord), tile);
                }
                yCoord++;
            }
        }
        return input;
    }

    private static void solvePartOne() throws IOException {
        HashMap<PointLong, Character> input = getInput();
        boolean changeMade;

        do {
            changeMade = false;
            for (Map.Entry<PointLong, Character> tileEntry : input.entrySet()) {
                if (tileEntry.getValue() != '.') {
                    continue;
                }
                changeMade = addTrace(input, tileEntry.getKey()) || changeMade;
            }
        } while (changeMade);

        long solution =  0;
        for (Map.Entry<PointLong, Character> tileEntry : input.entrySet()) {
            solution += printTime(tileEntry.getValue(), tileEntry.getKey());
        }

//        printPretty(input);

        System.out.printf("The solution to part one is %s.%n", solution);
    }

    private static void printPretty(HashMap<PointLong, Character> input) {
        long maxX = input.keySet().stream().mapToLong(PointLong::x).max().orElseThrow();
        long maxY = input.keySet().stream().mapToLong(PointLong::y).max().orElseThrow();

        StringBuilder sb = new StringBuilder();
        for (long y = 0; y <= maxY; y++) {
            for (long x = 0; x <= maxX; x++) {
                sb.append(input.get(new PointLong(x, y)));
            }
            sb.append("\n");
        }
        System.out.println(sb);
    }

    private static boolean addTrace(HashMap<PointLong, Character> input, PointLong coord) {
        PointLong left = new PointLong(coord.x() + LEFT_UNIT.x(), coord.y() + LEFT_UNIT.y());
        PointLong right = new PointLong(coord.x() + RIGHT_UNIT.x(), coord.y() + RIGHT_UNIT.y());
        PointLong up = new PointLong(coord.x() + UP_UNIT.x(), coord.y() + UP_UNIT.y());
        PointLong down = new PointLong(coord.x() + DOWN_UNIT.x(), coord.y() + DOWN_UNIT.y());
        if (input.getOrDefault(coord, '#') != '.') {
            return false;
        }
        if (
                ((isBlocker(input, left) || List.of('|', 'J', '7').contains(input.getOrDefault(left, 'x'))) && (isBlocker(input, up) || List.of('-', 'J', 'L').contains(input.getOrDefault(up, 'x')))) ||
                        (List.of('-', '7', 'J').contains(input.getOrDefault(right, 'x')) && List.of('|', 'L', 'J').contains(input.getOrDefault(down, 'x')))
        ) {
            char trace = 'F';
            input.put(coord, trace);
            return true;
        }
        if (
                ((isBlocker(input, left) || List.of('|', 'J', '7').contains(input.getOrDefault(left, 'x'))) && (isBlocker(input, right) || List.of('|', 'F', 'L').contains(input.getOrDefault(right, 'x')))) ||
                        (List.of('|', 'F', '7').contains(input.getOrDefault(up, 'x')) && List.of('|', 'L', 'J').contains(input.getOrDefault(down, 'x')))
        ) {
            char trace = '|';
            input.put(coord, trace);
            return true;
        }
        if (
                ((isBlocker(input, left) || List.of('|', 'J', '7').contains(input.getOrDefault(left, 'x'))) && (isBlocker(input, down) || List.of('-', 'F', '7').contains(input.getOrDefault(down, 'x')))) ||
                        (List.of('|', 'F', '7').contains(input.getOrDefault(up, 'x')) && List.of('-', '7', 'J').contains(input.getOrDefault(right, 'x')))
        ) {
            char trace = 'L';
            input.put(coord, trace);
            return true;
        }
        if (
                ((isBlocker(input, right) || List.of('|', 'F', 'L').contains(input.getOrDefault(right, 'x'))) && (isBlocker(input, up) || List.of('-', 'J', 'L').contains(input.getOrDefault(up, 'x')))) ||
                        (List.of('-', 'F', 'L').contains(input.getOrDefault(left, 'x')) && List.of('|', 'L', 'J').contains(input.getOrDefault(down, 'x')))
        ) {
            char trace = '7';
            input.put(coord, trace);
            return true;
        }
        if (
                ((isBlocker(input, right) || List.of('|', 'F', 'L').contains(input.getOrDefault(right, 'x'))) && (isBlocker(input, down) || List.of('-', 'F', '7').contains(input.getOrDefault(down, 'x')))) ||
                        (List.of('-', 'F', 'L').contains(input.getOrDefault(left, 'x')) && List.of('|', 'F', '7').contains(input.getOrDefault(up, 'x')))
        ) {
            char trace = 'J';
            input.put(coord, trace);
            return true;
        }
        if (
                ((isBlocker(input, up) || List.of('-', 'J', 'L').contains(input.getOrDefault(up, 'x'))) && (isBlocker(input, down) || List.of('-', 'F', '7').contains(input.getOrDefault(down, 'x')))) ||
                        (List.of('-', 'F', 'L').contains(input.getOrDefault(left, 'x')) && List.of('-', '7', 'J').contains(input.getOrDefault(right, 'x')))
        ) {
            char trace = '-';
            input.put(coord, trace);
            return true;
        }
        return false;
    }

    private static boolean isBlocker(HashMap<PointLong, Character> input, PointLong coord) {
        return !input.containsKey(coord) || input.get(coord) == '#';
    }

    private static long printTime(char tile, PointLong coord) {
        return (1 + coord.x() * 1000 + coord.y()) * printTimeForChar(tile);
    }

    private static long printTimeForChar(char tile) {
        return switch (tile) {
            case '|' -> 2;
            case '-' -> 3;
            case 'F' -> 5;
            case '7' -> 7;
            case 'L' -> 11;
            case 'J' -> 13;
            default -> 0;
        };
    }

    private static void solvePartTwo() throws IOException {
        HashMap<PointLong, Character> input = getInput();
        long solution =  0;

        System.out.printf("The solution to part two is %s.%n", solution);
    }
}
