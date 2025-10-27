package code;

import java.util.*;

public class StringPermutations {

    // Recursive function to generate permutations
    public static void generatePermutations(String str, String prefix, Set<String> results) {
        if (str.isEmpty()) {
            results.add(prefix);
        } else {
            for (int i = 0; i < str.length(); i++) {
                String remaining = str.substring(0, i) + str.substring(i + 1);
                generatePermutations(remaining, prefix + str.charAt(i), results);
            }
        }
    }

    public static void main(String[] args) {
        // Example: java StringPermutations ABC true
        if (args.length < 2) {
            System.out.println("Usage: java StringPermutations <string> <allowDuplicates:true/false>");
            return;
        }

        String input = args[0];
        boolean allowDuplicates = Boolean.parseBoolean(args[1]);

        Set<String> results = allowDuplicates ? new LinkedHashSet<>() : new TreeSet<>();
        generatePermutations(input, "", results);

        System.out.println("Permutations of " + input + ":");
        for (String s : results) {
            System.out.println(s);
        }

        System.out.println("Total permutations: " + results.size());
    }
}
