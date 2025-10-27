package code;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class FileSearcher {

    // Recursive function to search files
    public static void searchFile(File directory, String fileName, boolean caseSensitive, List<String> results) {
        if (!directory.exists() || !directory.isDirectory()) {
            return;
        }

        File[] files = directory.listFiles();
        if (files == null) return;

        for (File file : files) {
            if (file.isDirectory()) {
                // Recursive call
                searchFile(file, fileName, caseSensitive, results);
            } else {
                String target = caseSensitive ? fileName : fileName.toLowerCase();
                String current = caseSensitive ? file.getName() : file.getName().toLowerCase();

                if (current.equals(target)) {
                    results.add(file.getAbsolutePath());
                }
            }
        }
    }

    public static void main(String[] args) {
        // Example: java RecursiveFileSearch "C:\Users\YourName\Documents" file.txt true
        if (args.length < 3) {
            System.out.println("Usage: java RecursiveFileSearch <directory> <fileName> <caseSensitive:true/false>");
            return;
        }

        String dirPath = args[0];
        String fileName = args[1];
        boolean caseSensitive = Boolean.parseBoolean(args[2]);

        File directory = new File(dirPath);
        if (!directory.exists()) {
            System.out.println("Error: Directory does not exist.");
            return;
        }

        List<String> results = new ArrayList<>();
        searchFile(directory, fileName, caseSensitive, results);

        if (results.isEmpty()) {
            System.out.println("File not found: " + fileName);
        } else {
            System.out.println("Found " + results.size() + " occurrence(s) of " + fileName + ":");
            for (String path : results) {
                System.out.println(path);
            }
        }
    }
}
