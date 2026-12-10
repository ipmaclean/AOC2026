package org.aoc2026.day10;

import org.aoc2026.utils.PointLong;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class RobotCoordsTest {

    @Test
    void givenTwoRobotCoords_whenListsAreTheSame_thenEqual() {
        List<PointLong> coords1 = List.of(
                new PointLong(1, 5),
                new PointLong(7, 2),
                new PointLong(-4, 15),
                new PointLong(621, 56)
        );
        RobotCoords robotCoords1 = new RobotCoords(coords1, null);
        List<PointLong> coords2 = List.of(
                new PointLong(1, 5),
                new PointLong(7, 2),
                new PointLong(-4, 15),
                new PointLong(621, 56)
        );
        RobotCoords robotCoords2 = new RobotCoords(coords2, List.of(1L,2L,3L));

        assertEquals(robotCoords1, robotCoords2);
    }

    @Test
    void givenTwoRobotCoords_whenListsAreTheDifferent_thenNotEqual() {
        List<PointLong> coords1 = List.of(
                new PointLong(1, 5),
                new PointLong(7, 2),
                new PointLong(-4, 15),
                new PointLong(621, 56)
        );
        RobotCoords robotCoords1 = new RobotCoords(coords1);
        List<PointLong> coords2 = List.of(
                new PointLong(1, 5),
                new PointLong(5, 2),
                new PointLong(-4, 15),
                new PointLong(621, 56)
        );
        RobotCoords robotCoords2 = new RobotCoords(coords2);

        assertNotEquals(robotCoords1, robotCoords2);
    }
}