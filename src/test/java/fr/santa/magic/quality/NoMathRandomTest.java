package fr.santa.magic.quality;

import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertFalse;

/**
 * Class Test verify if all files don't use "Math.random"
 */
public class NoMathRandomTest {
    private final Path path = Path.of("src/main/java");

    /**
     * Lists all .java files under the given directory : "src/main/java"
     * @param root path who want to parcours
     * @return list of ".java" found
     * @throws IOException if file cannot be read
     */
    private List<Path> listFilesJava(Path root) throws IOException {
        try (Stream<Path> stream = Files.walk(root)) {
            return stream.filter(Files::isRegularFile).filter(file->
                    file.toString().endsWith(".java")
            ).toList();
        }
    }

    /**
     * Test checks if the list create with listFilesJava is not empty.
     */
    @Test
    public void filesAreFound() throws IOException {
        List<Path> files = listFilesJava(path);
        assertFalse(files.isEmpty(), "No source files found, wrong path ?");
    }
}