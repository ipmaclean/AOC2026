package org.aoc2026.utils;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class Utils {
    private Utils() {}

    public static long modulo(long x, long y) {
        long result = x % y;
        if (result < 0) {
            result += y;
        }
        return result;
    }

    public static String replaceCharAtIndex(String oldString, int index, char newChar) {
        char[] charArray = oldString.toCharArray();
        charArray[index] = newChar;
        return String.valueOf(charArray);
    }

    public static Set<Long> getFactors(long n) {
        Set<Long> factors = new HashSet<>();
        int step = n % 2 == 0 ? 1 : 2;
        for (long i = 1; i <= Math.sqrt((double) n); i += step) {
            if (n % i == 0) {
                factors.add(i);
                factors.add(n / i);
            }
        }
        return factors;
    }

    public static <T> List<List<T>> findCombinationsOfSizeR(List<T> values, int r) {
        List<List<T>> result = new ArrayList<>();
        // To store current combination
        List<T> data = new ArrayList<>();
        combinationUtil(0, r, data, result, values);
        return result;
    }

    private static <T> void combinationUtil(int ind, int r, List<T> data, List<List<T>> result, List<T> values) {
        int n = values.size();
        // If size of current combination is r
        if (data.size() == r) {
            result.add(new ArrayList<>(data));
            return;
        }

        for (int i = ind; i < n; i++) {
            data.add(values.get(i));
            combinationUtil(i + 1, r, data, result, values);
            // Backtrack to find other combinations
            data.removeLast();
        }
    }

    public static <T> List<List<T>> findCombinationsOfSizeRWithRepeats(List<T> values, int r) {
        List<List<T>> result = new ArrayList<>();
        // To store current combination
        List<T> data = new ArrayList<>();
        combinationUtilWithRepeats(r, data, result, values);
        return result;
    }

    private static <T> void combinationUtilWithRepeats(int r, List<T> data, List<List<T>> result, List<T> values) {
        int n = values.size();
        // If size of current combination is r
        if (data.size() == r) {
            result.add(new ArrayList<>(data));
            return;
        }

        for (int i = 0; i < n; i++) {
            data.add(values.get(i));
            combinationUtilWithRepeats(r, data, result, values);
            // Backtrack to find other combinations
            data.removeLast();
        }
    }

    public static <T> Collector<T, ?, T> toSingleton() {
        return Collectors.collectingAndThen(
                Collectors.toList(),
                list -> {
                    if (list.size() != 1) {
                        throw new IllegalStateException();
                    }
                    return list.getFirst();
                }
        );
    }
}
