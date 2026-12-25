package hexlet.code;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DifferTest {

  private static final String EXPECTED =
      """
            {
              - follow: false
                host: hexlet.io
              - proxy: 123.234.53.22
              - timeout: 50
              + timeout: 20
              + verbose: true
            }""";

  @Test
  void testGenerateForFlatJson() throws Exception {
    String filepath1 = "src/test/resources/fixtures/file1.json";
    String filepath2 = "src/test/resources/fixtures/file2.json";

    String actual = Differ.generate(filepath1, filepath2);
    assertEquals(EXPECTED, actual);
  }

  @Test
  void testGenerateForFlatYaml() throws Exception {
    String filepath1 = "src/test/resources/fixtures/file1.yml";
    String filepath2 = "src/test/resources/fixtures/file2.yml";

    String actual = Differ.generate(filepath1, filepath2);
    assertEquals(EXPECTED, actual);
  }
}
