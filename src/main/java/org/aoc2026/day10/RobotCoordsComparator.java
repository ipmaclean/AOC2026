package org.aoc2026.day10;

import org.aoc2026.utils.tuple.Tuple2;

import java.util.Comparator;

public class RobotCoordsComparator implements Comparator<Tuple2<RobotCoords, Long>> {
    @Override
    public int compare(Tuple2<RobotCoords, Long> o1, Tuple2<RobotCoords, Long> o2) {
        return Long.compare(o1.x().getDistancesToShelters().stream().mapToLong(x -> x).max().orElseThrow() + o1.y(), o2.x().getDistancesToShelters().stream().mapToLong(x -> x).max().orElseThrow() + o2.y());
    }
}
