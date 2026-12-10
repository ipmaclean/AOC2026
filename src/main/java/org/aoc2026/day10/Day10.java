package org.aoc2026.day10;

import org.aoc2026.utils.PointLong;
import org.aoc2026.utils.tuple.Tuple2;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.*;

public class Day10 {

    private static final String INPUT_FILE_NAME = "day10/input.txt";

    private static final List<PointLong> ADJACENT_UNIT_VECTORS = List.of(
            new PointLong(1, 0),
            new PointLong(-1, 0),
            new PointLong(0, 1),
            new PointLong(0, -1)
    );

    private Day10() {
        throw new IllegalStateException("Utility class");
    }

    public static void solve() throws IOException {
        solvePartOne();
        solvePartTwo();
    }

    private static List<HashMap<PointLong, Character>> getInput() throws IOException {
        InputStream inputStream = Day10.class.getClassLoader().getResourceAsStream(INPUT_FILE_NAME);
        List<HashMap<PointLong, Character>> input = new ArrayList<>();

        assert inputStream != null;
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream))) {
            String line;
            do {
                HashMap<PointLong, Character> map = new HashMap<>();
                long yCoord = 0;
                while ((line = reader.readLine()) != null && !line.isBlank()) {
                    long xCoord = 0;
                    for (char tile : line.toCharArray()) {
                        map.put(new PointLong(xCoord++, yCoord), tile);
                    }
                    yCoord++;
                }
                input.add(map);
            } while (line != null);
        }
        return input;
    }

    private static void solvePartOne() throws IOException {
        List<HashMap<PointLong, Character>> input = getInput();
        long solution = 1;

        for (HashMap<PointLong, Character> map : input) {
            long mapSolution = 0;
            List<PointLong> startingPositions = map.entrySet().stream()
                    .filter(x -> x.getValue() == '@')
                    .map(Map.Entry::getKey)
                    .toList();
            for (PointLong startingPosition : startingPositions) {
                mapSolution += getDistanceToShelter(map, startingPosition);
            }
            solution *= mapSolution;
        }

        System.out.printf("The solution to part one is %s.%n", solution);
    }

    private static long getDistanceToShelter(HashMap<PointLong, Character> map, PointLong startingPosition) {
        Set<PointLong> visitedCoords = new HashSet<>();
        Queue<Tuple2<PointLong, Long>> coordsToVisit = new ArrayDeque<>();
        coordsToVisit.add(new Tuple2<>(startingPosition, 0L));
        visitedCoords.add(startingPosition);
        while (!coordsToVisit.isEmpty()) {
            Tuple2<PointLong, Long> currentState = coordsToVisit.remove();
            PointLong currentCoord = currentState.x();
            long currentInstructionCount = currentState.y();

            if (map.get(currentCoord) == 'S') {
                return currentInstructionCount;
            }
            for (PointLong adjacentUnitVector : ADJACENT_UNIT_VECTORS) {
                PointLong nextCoord = new PointLong(
                        currentCoord.x() + adjacentUnitVector.x(),
                        currentCoord.y() + adjacentUnitVector.y()
                );
                if (map.get(nextCoord) != '#' && !visitedCoords.contains(nextCoord)) {
                    coordsToVisit.add(new Tuple2<>(nextCoord, currentInstructionCount + 1));
                    visitedCoords.add(nextCoord);
                }
            }
        }
        throw new IllegalStateException();
    }

    private static void solvePartTwo() throws IOException {
        List<HashMap<PointLong, Character>> input = getInput();
        long solution = 1;

        for (HashMap<PointLong, Character> map : input) {
            List<PointLong> startingPositions = map.entrySet().stream()
                    .filter(x -> x.getValue() == '@')
                    .map(Map.Entry::getKey)
                    .toList();
            List<Long> distancesToShelters = new ArrayList<>();
            for (PointLong startingPosition : startingPositions) {
                distancesToShelters.add(getDistanceToShelter(map, startingPosition));
            }

            Set<RobotCoords> visitedRobotCoords = new HashSet<>();
            Queue<Tuple2<RobotCoords, Long>> coordsToVisit = new PriorityQueue<>(new RobotCoordsComparator());
            coordsToVisit.add(new Tuple2<>(new RobotCoords(startingPositions, distancesToShelters), 0L));
            while (!coordsToVisit.isEmpty()) {
                Tuple2<RobotCoords, Long> currentState = coordsToVisit.remove();
                RobotCoords currentRobotCoords = currentState.x();
                if (!visitedRobotCoords.add(currentRobotCoords)) {
                    continue;
                }
                long currentInstructionCount = currentState.y();

                if (currentRobotCoords.getCoords().stream().filter(coord -> map.get(coord) == 'S').count() == currentRobotCoords.getCoords().size()) {
                    solution *= currentInstructionCount;
                    break;
                }
                for (PointLong adjacentUnitVector : ADJACENT_UNIT_VECTORS) {
                    List<PointLong> nextCoords = new ArrayList<>();
                    for (PointLong currentCoord : currentRobotCoords.getCoords()) {
                        PointLong nextCoord = new PointLong(
                                currentCoord.x() + adjacentUnitVector.x(),
                                currentCoord.y() + adjacentUnitVector.y()
                        );
                        if (map.get(nextCoord) == '#') {
                            nextCoords.add(currentCoord);
                        } else {
                            nextCoords.add(nextCoord);
                        }
                    }
                    List<Long> nextDistancesToShelters = new ArrayList<>();
                    for (PointLong nextCoord : nextCoords) {
                        nextDistancesToShelters.add(getDistanceToShelter(map, nextCoord));
                    }
                    RobotCoords nextRobotCoords = new RobotCoords(nextCoords, nextDistancesToShelters);
                    if (!visitedRobotCoords.contains(nextRobotCoords)) {
                        coordsToVisit.add(new Tuple2<>(nextRobotCoords, currentInstructionCount + 1));
                    }
                }
            }
        }
        System.out.printf("The solution to part two is %s.%n", solution);
    }
}
