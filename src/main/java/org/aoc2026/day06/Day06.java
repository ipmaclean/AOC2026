package org.aoc2026.day06;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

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
        long solution =  jumpToCentre(input, cornerNode, Set.of(), jumpsNeeded);

        System.out.printf("The solution to part one is %s.%n", solution);
    }

    private static int jumpToCentre(HashMap<Integer, Set<Integer>> input, int startNode, Set<Integer> nodesToIgnore, int jumpsNeeded) {
        Set<Integer> connectedNodes = input.get(startNode);
        Set<Integer> nextNodeInDiagonally = new HashSet<>();
        Set<Integer> nextNodesToIgnore = new HashSet<>();
        for (int connectedNode : connectedNodes) {
            if (nodesToIgnore.contains(connectedNode)) {
                continue;
            }
            nextNodesToIgnore.add(connectedNode);
            if (nextNodeInDiagonally.isEmpty()) {
                nextNodeInDiagonally = new HashSet<>(input.get(connectedNode));
            }
            else {
                // intersection of the sets
                nextNodeInDiagonally.retainAll(input.get(connectedNode));
            }
        }
        int nextNode = nextNodeInDiagonally.stream().filter(x -> x != startNode).findFirst().orElseThrow(() -> new IllegalStateException("Could not find next jump to centre"));
        if (--jumpsNeeded == 0) {
            return nextNode;
        }
        return jumpToCentre(input, nextNode, nextNodesToIgnore, jumpsNeeded);
    }

    private static void solvePartTwo() throws IOException {
        HashMap<Integer, Set<Integer>> input = getInput();
        long solution =  0;

        System.out.printf("The solution to part two is %s.%n", solution);
    }
}
