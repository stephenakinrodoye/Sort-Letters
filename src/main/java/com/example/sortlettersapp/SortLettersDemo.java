package com.example.sortlettersapp;

import java.util.*;
import java.util.stream.Collectors;

public class SortLettersDemo {
    public static void main(String[] args) {
        List<Character> letters = new ArrayList<>();
        Random rnd = new Random();            // use new Random(42) for deterministic output
        for (int i = 0; i < 30; i++) {
            letters.add((char) ('a' + rnd.nextInt(26)));
        }

        List<Character> ascending = new ArrayList<>(letters);
        Collections.sort(ascending);

        List<Character> descending = new ArrayList<>(letters);
        descending.sort(Comparator.reverseOrder());

        List<Character> ascendingNoDup = ascending.stream()
                .distinct()
                .collect(Collectors.toList());

        System.out.println("Original (random 30):       " + join(letters));
        System.out.println("Sorted ascending:           " + join(ascending));
        System.out.println("Sorted descending:          " + join(descending));
        System.out.println("Ascending (no duplicates):  " + join(ascendingNoDup));
    }

    private static String join(List<Character> list) {
        return list.stream().map(String::valueOf).collect(Collectors.joining(" "));
    }
}

