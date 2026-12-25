package hexlet.code;

import org.junit.jupiter.api.Test;

import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertEquals;

class DifferTest {

  private static String readFixture(String name) throws Exception {
    return Files.readString(Path.of("src/test/resources/fixtures/" + name)).trim();
  }

  @Test
  void testStylishForJson() throws Exception {
    String expected = readFixture("expected_stylish.txt");
    String actual = Differ.generate(
            "src/test/resources/fixtures/file1.json",
            "src/test/resources/fixtures/file2.json"
    );
    assertEquals(expected, actual);
  }

  @Test
  void testStylishForYaml() throws Exception {
    String expected = readFixture("expected_stylish.txt");
    String actual = Differ.generate(
            "src/test/resources/fixtures/file1.yml",
            "src/test/resources/fixtures/file2.yml"
    );
    assertEquals(expected, actual);
  }
}