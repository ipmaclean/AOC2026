package org.aoc2026.day10;

import lombok.Getter;
import org.aoc2026.utils.PointLong;

import java.util.List;
import java.util.Objects;

@Getter
public class RobotCoords {

    private final List<PointLong> coords;
    private final List<Long> distancesToShelters;

    public RobotCoords(List<PointLong> coords) {
        this.coords = coords;
        distancesToShelters = null;
    }

    public RobotCoords(List<PointLong> coords, List<Long> distancesToShelters) {
        this.coords = coords;
        this.distancesToShelters = distancesToShelters;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof RobotCoords that)) return false;
        for (int i = 0; i < coords.size(); i++) {
            if (!this.coords.get(i).equals(that.coords.get(i))) {
                return false;
            }
        }
        return true;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(coords);
    }
}
