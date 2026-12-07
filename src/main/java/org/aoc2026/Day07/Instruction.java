package org.aoc2026.Day07;

import lombok.Getter;
import org.aoc2026.utils.PointLong;

@Getter
public class Instruction {

    private final String name;
    private final InstructionType type;
    private PointLong coord = null;
    private String reference1 = null;
    private String reference2 = null;

    public Instruction(String name, String reference1, String reference2) {
        this.name = name;
        this.type = InstructionType.BETWEEN;
        this.reference1 = reference1;
        this.reference2 = reference2;
    }

    public Instruction(String name, PointLong coord, String reference1) {
        this.name = name;
        this.type = InstructionType.TRANSLATION;
        this.coord = coord;
        this.reference1 = reference1;
    }

    public Instruction(String name, PointLong coord) {
        this.name = name;
        this.type = InstructionType.COORDINATE;
        this.coord = coord;
    }

}
