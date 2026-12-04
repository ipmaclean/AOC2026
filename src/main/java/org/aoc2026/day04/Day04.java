package org.aoc2026.day04;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

import static org.aoc2026.utils.Utils.replaceCharAtIndex;

public class Day04 {

    private static final String INPUT_FILE_NAME = "day04/input.txt";

    private Day04() {
        throw new IllegalStateException("Utility class");
    }

    public static void solve() throws IOException {
        solvePartOne();
        solvePartTwo();
    }

    private static List<String> getInput() throws IOException {
        InputStream inputStream = Day04.class.getClassLoader().getResourceAsStream(INPUT_FILE_NAME);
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
        long solution =  0;
        for (String barcode : getInput()) {
            solution += findShortestInstructionLength(barcode);
        }
        System.out.printf("The solution to part one is %s.%n", solution);
    }

    public static long findShortestInstructionLength(String barcode) {
        for (int i = 1; i < barcode.length(); i++) {
            String localBarcode = barcode;
            if (barcode.length() % i != 0) {
                localBarcode = barcode + barcode.substring(barcode.length() % i, i);
            }
            if (instructionLengthWorks(localBarcode, i)) {
                return i;
            }
        }
        return barcode.length();
    }

    private static boolean instructionLengthWorks(String barcode, int instructionLength) {
        String initialSlice = "";
        for (int i = 1; i < barcode.length() / instructionLength; i++) {
            if (i == 1) {
                initialSlice = barcode.substring(0, i * instructionLength);
            }
            for (int j = 0; j < instructionLength; j++) {
                char charToCompare = barcode.charAt(i * instructionLength + j);
                if (charToCompare == '?') {
                    continue;
                }
                if (initialSlice.charAt(j) == '?') {
                    initialSlice = replaceCharAtIndex(initialSlice, j, charToCompare);
                    continue;
                }
                if (initialSlice.charAt(j) != charToCompare) {
                    return false;
                }
            }
        }
        return true;
    }

    private static void solvePartTwo() throws IOException {
        List<String> input = getInput();
        String longBarcode = String.join("", input);

        System.out.printf("The solution to part two is %s.%n", findShortestInstructionLength(longBarcode));
    }
}
