package test;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.io.File;
import java.util.*;

// ✅ Add these imports
import code.FileSearcher;
import code.StringPermutations;

public class RecursiveTest {

    @Test
    public void testFileSearchFound() {
        List<String> results = new ArrayList<>();
        File testDir = new File("testData");  // Folder for test files
        FileSearcher.searchFile(testDir, "sample.txt", true, results);
        assertTrue(results.size() > 0, "File should be found");
    }

    @Test
    public void testFileSearchNotFound() {
        List<String> results = new ArrayList<>();
        File testDir = new File("testData");
        FileSearcher.searchFile(testDir, "nonexistent.txt", true, results);
        assertEquals(0, results.size(), "File should not be found");
    }

    @Test
    public void testPermutationsCount() {
        Set<String> results = new HashSet<>();
        StringPermutations.generatePermutations("ABC", "", results);
        assertEquals(6, results.size(), "ABC should have 6 permutations");
    }

    @Test
    public void testEmptyStringPermutation() {
        Set<String> results = new HashSet<>();
        StringPermutations.generatePermutations("", "", results);
        assertEquals(1, results.size(), "Empty string should yield one permutation: '' ");
    }
}
