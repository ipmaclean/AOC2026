package org.aoc2026.day06;

import org.aoc2026.utils.PointLong;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

import static org.aoc2026.utils.Utils.toSingleton;

public class Day06 {

    private static final String INPUT_FILE_NAME = "day06/input.txt";

    private Day06() {
        throw new IllegalStateException("Utility class");
    }

    public static void solve() throws IOException {
        solvePartOne();
        solvePartTwo();
    }

    private static HashMap<Integer, Set<Integer>> getInput() throws IOException {
        InputStream inputStream = Day06.class.getClassLoader().getResourceAsStream(INPUT_FILE_NAME);
        HashMap<Integer, Set<Integer>> input = new HashMap<>();
        Pattern pattern = Pattern.compile("\\d+");

        assert inputStream != null;
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream))) {
            String line;
            while ((line = reader.readLine()) != null) {
                Matcher matcher = pattern.matcher(line);
                int counter = 0;
                int firstMatch = -1;
                Set<Integer> otherMatches = new HashSet<>();
                while (matcher.find()) {
                    String match = matcher.group();
                    if (counter++ == 0) {
                        firstMatch = Integer.parseInt(match);
                    } else {
                        otherMatches.add(Integer.parseInt(match));
                    }
                }
                upsertNode(input, firstMatch, otherMatches);
                for (int node : otherMatches) {
                    Set<Integer> originalNode = new HashSet<>();
                    originalNode.add(firstMatch);
                    upsertNode(input, node, originalNode);
                }

            }
        }
        return input;
    }

    private static void upsertNode(HashMap<Integer, Set<Integer>> input, int firstMatch, Set<Integer> otherMatches) {
        if (!input.containsKey(firstMatch)) {
            input.put(firstMatch, otherMatches);
        }
        else {
            input.get(firstMatch).addAll(otherMatches);
        }
    }

    private static void solvePartOne() throws IOException {
        HashMap<Integer, Set<Integer>> input = getInput();
        // Jump in from a corner to the centre
        int jumpsNeeded = ((int) Math.sqrt(input.size()) - 1) / 2;
        int cornerNode = input.entrySet().stream().filter(x -> x.getValue().size() == 2).findFirst().map(Map.Entry::getKey).orElseThrow(() -> new IllegalStateException("Could not find corner node"));
        long solution =  jumpDiagonally(input, cornerNode, Set.of(), jumpsNeeded);

        System.out.printf("The solution to part one is %s.%n", solution);
    }

    private static void solvePartTwo() throws IOException {
        HashMap<Integer, Set<Integer>> input = getInput();

        int[] cornerNodes = input.entrySet().stream().filter(x -> x.getValue().size() == 2).map(Map.Entry::getKey).mapToInt(x -> x).toArray();
        List<PointLong> basicOrthogonalCoords = List.of(new PointLong(1, 0), new PointLong(0, 1));
        // Could have probably done this neatly by assuming it's a linear transformation and solving a matrix equation
        // But instead we are trying all 8 orientations and seeing which one ends up as a simple translation of the correct coordinates
        for (int i = 0; i < 8; i++) {
            HashMap<Integer, PointLong> coordinatesMap = new HashMap<>();
            int cornerNode = cornerNodes[i / 2];
            coordinatesMap.put(cornerNode, new PointLong(0, 0));

            // find next diagonal node
            int nextDiagonal = jumpDiagonally(input, cornerNode, Set.of(), 1);
            jumpDiagonallyAndMapCoords(input, coordinatesMap, cornerNode, new PointLong(0, 0), Set.of());

            var connectedNodes = input.get(cornerNode).stream().filter(x -> x != nextDiagonal).mapToInt(x -> x).toArray();

            mapDiagonals(input, coordinatesMap, connectedNodes[0], basicOrthogonalCoords.get(i % 2), basicOrthogonalCoords.get(i % 2), Set.of(cornerNode));
            mapDiagonals(input, coordinatesMap, connectedNodes[1], basicOrthogonalCoords.get((i + 1) % 2), basicOrthogonalCoords.get((i + 1) % 2), Set.of(cornerNode));

            HashMap<Integer, PointLong> coordinatesWithCorrectOrientation = new HashMap<>();
            coordinatesWithCorrectOrientation.put(1, new PointLong(47, 30));
            coordinatesWithCorrectOrientation.put(2, new PointLong(29, 59));
            coordinatesWithCorrectOrientation.put(3, new PointLong(56, 35));
            long xDiff = 0;
            long yDiff = 0;
            boolean foundSolution = true;
            for (int j = 1; j <= 3; j++) {
                long newXDiff = coordinatesWithCorrectOrientation.get(j).x() - coordinatesMap.get(j).x();
                long newYDiff = coordinatesWithCorrectOrientation.get(j).y() - coordinatesMap.get(j).y();
                if (j != 1 && (xDiff != newXDiff || yDiff != newYDiff)) {
                    foundSolution = false;
                    break;
                }
                xDiff = newXDiff;
                yDiff = newYDiff;
            }

            if (foundSolution) {
                System.out.printf("The solution to part two is %s,%s.%n", coordinatesMap.get(2026).x() + xDiff, coordinatesMap.get(2026).y() + yDiff);
                break;
            }
        }
    }

    private static int jumpDiagonally(HashMap<Integer, Set<Integer>> input, int startNode, Set<Integer> nodesToIgnore, int jumpsNeeded) {
        Set<Integer> connectedNodes = input.get(startNode);
        Set<Integer> nextNodesToIgnore = new HashSet<>();
        int nextNode = getNextDiagonalNode(input, startNode, nodesToIgnore, connectedNodes, nextNodesToIgnore);
        if (--jumpsNeeded == 0) {
            return nextNode;
        }
        return jumpDiagonally(input, nextNode, nextNodesToIgnore, jumpsNeeded);
    }

    private static void mapDiagonals(HashMap<Integer, Set<Integer>> input, HashMap<Integer, PointLong> coordinatesMap, int startNode, PointLong startingCoord, PointLong coordIterator, Set<Integer> nodesToIgnore) {
        coordinatesMap.put(startNode, startingCoord);
        int nextDiagonal = jumpDiagonally(input, startNode, nodesToIgnore, 1);
        if (nextDiagonal == -1) {
            return;
        }
        jumpDiagonallyAndMapCoords(input, coordinatesMap, startNode, startingCoord, nodesToIgnore);
        int nextOrthogonalNode = input.get(startNode).stream().filter(x -> !coordinatesMap.containsKey(x)).collect(toSingleton());
        mapDiagonals(input, coordinatesMap, nextOrthogonalNode, new PointLong(startingCoord.x() + coordIterator.x(), startingCoord.y() + coordIterator.y()), coordIterator, Set.of(startNode));
    }

    private static void jumpDiagonallyAndMapCoords(HashMap<Integer, Set<Integer>> input, HashMap<Integer, PointLong> coordinatesMap, int startNode, PointLong startingCoord, Set<Integer> nodesToIgnore) {
        Set<Integer> connectedNodes = input.get(startNode);
        Set<Integer> nextNodesToIgnore = new HashSet<>();
        int nextNode = getNextDiagonalNode(input, startNode, nodesToIgnore, connectedNodes, nextNodesToIgnore);
        if (nextNode == -1) {
            return;
        }
        PointLong nextNodeCoord = new PointLong(startingCoord.x() + 1, startingCoord.y() + 1);
        coordinatesMap.put(nextNode, nextNodeCoord);
        jumpDiagonallyAndMapCoords(input, coordinatesMap, nextNode, nextNodeCoord, nextNodesToIgnore);
    }

    private static int getNextDiagonalNode(HashMap<Integer, Set<Integer>> input, int startNode, Set<Integer> nodesToIgnore, Set<Integer> connectedNodes, Set<Integer> nextNodesToIgnore) {
        Set<Integer> nextNodeDiagonally = new HashSet<>();
        Set<Integer> filteredConnectedNodes = connectedNodes.stream().filter(x -> !nodesToIgnore.contains(x)).collect(Collectors.toSet());
        if (filteredConnectedNodes.size() != 2) {
            return -1;
        }
        for (int connectedNode : filteredConnectedNodes) {
            nextNodesToIgnore.add(connectedNode);
            if (nextNodeDiagonally.isEmpty()) {
                nextNodeDiagonally = new HashSet<>(input.get(connectedNode));
            }
            else {
                // intersection of the sets
                nextNodeDiagonally.retainAll(input.get(connectedNode));
            }
        }
        return nextNodeDiagonally.stream().filter(x -> x != startNode).findFirst().orElse(-1);
    }
}
