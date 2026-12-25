package hexlet.code;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.Test;

class DifferTest {

  private static final ObjectMapper MAPPER = new ObjectMapper();

  private static String readFixture(String name) throws Exception {
    return Files.readString(Path.of("src/test/resources/fixtures/" + name))
        .replace("\r\n", "\n")
        .trim();
  }

  @Test
  void testDefaultFormatForJson() throws Exception {
    String expected = readFixture("expected_stylish.txt");
    String actual =
        Differ.generate(
            "src/test/resources/fixtures/file1.json", "src/test/resources/fixtures/file2.json");
    assertEquals(expected, actual);
  }

  @Test
  void testStylishForJson() throws Exception {
    String expected = readFixture("expected_stylish.txt");
    String actual =
        Differ.generate(
            "src/test/resources/fixtures/file1.json",
            "src/test/resources/fixtures/file2.json",
            "stylish");
    assertEquals(expected, actual);
  }

  @Test
  void testStylishForYaml() throws Exception {
    String expected = readFixture("expected_stylish.txt");
    String actual =
        Differ.generate(
            "src/test/resources/fixtures/file1.yml", "src/test/resources/fixtures/file2.yml");
    assertEquals(expected, actual);
  }

  @Test
  void testPlainForJson() throws Exception {
    String expected = readFixture("expected_plain.txt");
    String actual =
        Differ.generate(
            "src/test/resources/fixtures/file1.json",
            "src/test/resources/fixtures/file2.json",
            "plain");
    assertEquals(expected, actual);
  }

  @Test
  void testPlainForYaml() throws Exception {
    String expected = readFixture("expected_plain.txt");
    String actual =
        Differ.generate(
            "src/test/resources/fixtures/file1.yml",
            "src/test/resources/fixtures/file2.yml",
            "plain");
    assertEquals(expected, actual);
  }

  @Test
  void testJsonForJson() throws Exception {
    String expected = readFixture("expected_json.json");
    String actual =
        Differ.generate(
            "src/test/resources/fixtures/file1.json",
            "src/test/resources/fixtures/file2.json",
            "json");

    JsonNode expectedTree = MAPPER.readTree(expected);
    JsonNode actualTree = MAPPER.readTree(actual);
    assertEquals(expectedTree, actualTree);
  }

  @Test
  void testJsonForYaml() throws Exception {
    String expected = readFixture("expected_json.json");
    String actual =
        Differ.generate(
            "src/test/resources/fixtures/file1.yml",
            "src/test/resources/fixtures/file2.yml",
            "json");

    JsonNode expectedTree = MAPPER.readTree(expected);
    JsonNode actualTree = MAPPER.readTree(actual);
    assertEquals(expectedTree, actualTree);
  }

  @Test
  void testUnknownFormat() {
    assertThrows(
        IllegalArgumentException.class,
        () ->
            Differ.generate(
                "src/test/resources/fixtures/file1.json",
                "src/test/resources/fixtures/file2.json",
                "unknown"));
  }
}
