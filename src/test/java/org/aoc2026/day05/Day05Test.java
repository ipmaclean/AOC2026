package org.aoc2026.day05;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.aoc2026.day05.Day05.performInstruction;
import static org.junit.jupiter.api.Assertions.*;

class Day05Test {

    @ParameterizedTest
    @CsvSource({
            "[4], 0, 4",
            "[2], 5, 52",
            "[5], 43, 435",
            "[*5], 0, 0",
            "[*3], 7, 21",
            "[/3], 21, 7",
            "[/3], 25, 8",
            "[/2], 25, 12",
            "[3->6], 15, 15",
            "[3->6], 37, 67",
            "[7->1], 7412777, 1412111",
            "[oct], 5413234, 24514562",
            "[oct], 6, 6",
            "[oct], 0, 0",
            "[bksp], 0, 0",
            "[bksp], 7, 0",
            "[bksp], 17, 1",
            "[bksp], 175, 17",
    })
    void givenInstruction_whenPerformInstruction_thenCorrectSolutionFound(String instruction, long input, long expected) {
        assertEquals(expected, performInstruction(input, instruction));
    }
}
