package org.aoc2026.day04;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.aoc2026.day04.Day04.findShortestInstructionLength;
import static org.junit.jupiter.api.Assertions.*;

class Day04Test {

    @ParameterizedTest
    @CsvSource({
            "??o???o, 1",
            "rgbrgbrgbr, 3",
            "?rv, 2",
            "o??v???y, 5",
            "??bg?v??, 4",
            "??b?????, 1",
            "???, 1",
            "ob?y??b??r?b, 5",
            "r?rbr?ry, 6",
            "yb, 2",
            "?, 1",
            "y, 1",
            "???r???b???y???, 3",
            "???r???b???y??g, 5",
            "r?b, 3",
            "rrrrrrrb, 8",
            "v???????, 1",
            "?????v?????, 1",
            "?????????b, 1",
            "??????????, 1",
            "roygbvroygbvroygbvroyg, 6",
            "o?, 1",
            "o, 1",
            "rrgb??ob, 8",
    })
    void givenBarcode_whenFindShortestInstructionLength_thenCorrectSolutionFound(String barcode, long solution) {
        assertEquals(solution, findShortestInstructionLength(barcode));
    }
}