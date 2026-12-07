package org.aoc2026.Day07;

import org.aoc2026.utils.PointLong;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Day07 {

    private static final String INPUT_FILE_NAME = "day07/input.txt";

    private Day07() {
        throw new IllegalStateException("Utility class");
    }

    public static void solve() throws IOException {
        solvePartOne();
        solvePartTwo();
    }

    private static HashMap<String, Instruction> getInput() throws IOException {
        InputStream inputStream = Day07.class.getClassLoader().getResourceAsStream(INPUT_FILE_NAME);
        HashMap<String, Instruction> input = new HashMap<>();
        Pattern namePattern = Pattern.compile("[A-Z]+");
        Pattern numberPattern = Pattern.compile("[-+]?\\d+");

        assert inputStream != null;
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream))) {
            String line;
            while ((line = reader.readLine()) != null) {
                Matcher nameMatcher = namePattern.matcher(line);
                Matcher numberMatcher = numberPattern.matcher(line);
                List<String> names = new ArrayList<>();
                List<Long> coords = new ArrayList<>();
                while (nameMatcher.find()) {
                    names.add(nameMatcher.group());
                }
                while (numberMatcher.find()) {
                    coords.add(Long.parseLong(numberMatcher.group()));
                }
                if (line.contains("at")) {
                    input.put(
                            names.getFirst(),
                            new Instruction(
                                    names.getFirst(),
                                    new PointLong(
                                            coords.get(0),
                                            coords.get(1)
                                    )
                            )
                    );
                }
                else if (line.contains("from")) {
                    input.put(
                            names.get(0),
                            new Instruction(
                                    names.get(0),
                                    new PointLong(
                                            coords.get(0),
                                            coords.get(1)
                                    ),
                                    names.get(1)
                            )
                    );
                }
                else if (line.contains("between")) {
                    input.put(
                            names.get(0),
                            new Instruction(
                                    names.get(0),
                                    names.get(1),
                                    names.get(2)
                            )
                    );
                }
                else {
                    throw new IllegalArgumentException("Could not parse instruction");
                }
            }
        }
        return input;
    }

    private static void solvePartOne() throws IOException {
        HashMap<String, Instruction> input = getInput();
        PointLong solution =  getCoordinates("SHOVEL", input);

        System.out.printf("The solution to part one is %s,%s.%n", solution.x(), solution.y());
    }

    private static PointLong getCoordinates(String name, HashMap<String, Instruction> input) {
        Instruction instruction = input.get(name);
        return switch (instruction.getType()) {
            case COORDINATE     -> instruction.getCoord();
            case TRANSLATION    -> {
                PointLong nextPoint = getCoordinates(instruction.getReference1(), input);
                yield new PointLong(
                        nextPoint.x() + instruction.getCoord().x(),
                        nextPoint.y() + instruction.getCoord().y()
                        );
            }
            case BETWEEN        -> {
                PointLong nextPoint1 = getCoordinates(instruction.getReference1(), input);
                PointLong nextPoint2 = getCoordinates(instruction.getReference2(), input);
                yield new PointLong(
                        (nextPoint1.x() + nextPoint2.x()) / 2,
                        (nextPoint1.y() + nextPoint2.y()) / 2
                );
            }
            default -> throw new IllegalStateException("Invalid InstrcutionType: " + instruction.getType());
        };
    }

    private static void solvePartTwo() throws IOException {
        HashMap<String, Instruction> input = getInput();
        long solution =  0;

        System.out.printf("The solution to part two is %s.%n", solution);
    }
}
