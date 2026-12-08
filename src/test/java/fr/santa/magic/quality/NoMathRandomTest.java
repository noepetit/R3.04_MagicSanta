package fr.santa.magic.quality;

import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Checks that no source file uses "Math.random"
 */
public class NoMathRandomTest {
    private final List<Path> sourceRoots =
            List.of(Path.of("src/main/java"), Path.of("src/test/java") );
    /**
     * Lists all .java files under the given directory
     * @param root the directory to scan
     * @return list of ".java" found
     * @throws IOException if file cannot be read
     */
    private List<Path> listJavaFiles(Path root) throws IOException {
        try (Stream<Path> stream = Files.walk(root)) {
            return stream.filter(Files::isRegularFile).filter(file->
                    file.toString().endsWith(".java")
            ).toList();
        }
    }

    /**
     * list the files from "src/main/java" and "src/test/java"
     * @return list of ".java" found
     * @throws IOException if file cannot be read
     */
    private List<Path> listAllJavaFiles() throws IOException {
        List<Path> allFiles = new ArrayList<>();
        for (Path root : sourceRoots) {
            allFiles.addAll(listJavaFiles(root));
        }
        return allFiles;
    }

    /**
     * Checks that every source root contains at least one ".java" file
     */
    @Test
    public void filesAreFound() throws IOException {
        for (Path root : sourceRoots) {
            List<Path> files = listJavaFiles(root);
            assertFalse(files.isEmpty(), "No source files found in: " + root);
        }
    }

    /**
     * Test checks that no source file contains "Math.random"
     */
    @Test
    public void noSourceFileUsesMathRandom() throws IOException {
        List<Path> files = listAllJavaFiles();
        List<String> offenders = new ArrayList<>();
        String ownFileName = NoMathRandomTest.class.getSimpleName() + ".java";
        for (Path file : files) {
            if (file.getFileName().toString().equals(ownFileName)) {
                continue;
            }
            String content = Files.readString(file);
            if (content.contains("Math.random")){
                offenders.add(file.toString());
            }
        }
        assertTrue(offenders.isEmpty(), "Math.random is forbidden, the file(s) containing it are: "
                + offenders);
    }
}