package org.aoc2026.Day07;

import com.google.ortools.Loader;
import com.google.ortools.linearsolver.MPConstraint;
import com.google.ortools.linearsolver.MPObjective;
import com.google.ortools.linearsolver.MPSolver;
import com.google.ortools.linearsolver.MPVariable;
import org.aoc2026.utils.PointLong;
import org.aoc2026.utils.tuple.Tuple2;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.*;
import java.util.function.Function;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static org.aoc2026.utils.Utils.toSingleton;

public class Day07 {

    private static final String INPUT_FILE_NAME = "day07/input.txt";

    private Day07() {
        throw new IllegalStateException("Utility class");
    }

    public static void solve() throws IOException {
        solvePartOne();
        solvePartTwo();
    }

    private static List<Instruction> getInput() throws IOException {
        InputStream inputStream = Day07.class.getClassLoader().getResourceAsStream(INPUT_FILE_NAME);
        List<Instruction> input = new ArrayList<>();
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
                    input.add(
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
                    input.add(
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
                    input.add(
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
        List<Instruction> input = getInput();
        PointLong solution =  getCoordinates("SHOVEL", input);

        System.out.printf("The solution to part one is %s,%s.%n", solution.x(), solution.y());
    }

    private static PointLong getCoordinates(String name, List<Instruction> input) {
        Instruction instruction = input.stream().filter(x -> x.getName().equals(name)).collect(toSingleton());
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
        };
    }

    private static void solvePartTwo() throws IOException {
        Loader.loadNativeLibraries();
        MPSolver solver = MPSolver.createSolver("SCIP");
        if (solver == null) {
            throw new RuntimeException("SCIP solver unavailable.");
        }

        List<Instruction> input = getInput();
        HashMap<String, MPVariable> variables = new HashMap<>();

        for (Instruction instruction : input) {
            switch (instruction.getType()) {
                case COORDINATE -> {
                    Tuple2<MPConstraint, MPConstraint> constraint = setConstraint(solver, instruction.getCoord());
                    setVariable(variables, solver, constraint, instruction, Instruction::getName, 1);
                }
                case TRANSLATION ->  {
                    Tuple2<MPConstraint, MPConstraint> constraint = setConstraint(solver, instruction.getCoord());
                    setVariable(variables, solver, constraint, instruction, Instruction::getName, 1);
                    setVariable(variables, solver, constraint, instruction, Instruction::getReference1, -1);
                }
                case BETWEEN -> {
                    Tuple2<MPConstraint, MPConstraint> constraint = setConstraint(solver, new PointLong(0, 0));
                    setVariable(variables, solver, constraint, instruction, Instruction::getName, 2);
                    setVariable(variables, solver, constraint, instruction, Instruction::getReference1, -1);
                    setVariable(variables, solver, constraint, instruction, Instruction::getReference2, -1);
                }
            }
        }
        MPObjective objective = solver.objective();
        objective.setCoefficient(variables.get("X_x"), 1);
        objective.setCoefficient(variables.get("X_y"), 1);
        objective.setMaximization();

        final MPSolver.ResultStatus resultStatus = solver.solve();
        if (resultStatus == MPSolver.ResultStatus.OPTIMAL) {
            System.out.printf("The solution to part two is %s,%s.%n", (int) variables.get("X_x").solutionValue(), (int) variables.get("X_y").solutionValue());
        }
    }

    private static Tuple2<MPConstraint, MPConstraint> setConstraint(MPSolver solver, PointLong pointLong) {
        MPConstraint xConstraint = solver.makeConstraint((double) pointLong.x(), (double) pointLong.x());
        MPConstraint yConstraint = solver.makeConstraint((double) pointLong.y(), (double) pointLong.y());
        return new Tuple2<>(xConstraint, yConstraint);
    }

    private static void setVariable (
            HashMap<String, MPVariable> variables,
            MPSolver solver,
            Tuple2<MPConstraint, MPConstraint> constraint,
            Instruction instruction,
            Function<Instruction, String> nameGetter,
            double coefficient) {

        String name = nameGetter.apply(instruction);

        MPVariable xVariable = variables.computeIfAbsent(
                name + "_x",
                key -> solver.makeIntVar(0, MPSolver.infinity(), key)
        );
        MPVariable yVariable = variables.computeIfAbsent(
                name + "_y",
                key -> solver.makeIntVar(0, MPSolver.infinity(), key)
        );
        constraint.x().setCoefficient(xVariable, coefficient);
        constraint.y().setCoefficient(yVariable, coefficient);
    }
}
