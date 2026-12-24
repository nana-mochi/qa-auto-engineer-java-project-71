package hexlet.code;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TreeSet;

public class Differ {

  public static String generate(String filepath1, String filepath2) throws IOException {
    Map<String, Object> data1 = readJson(filepath1);
    Map<String, Object> data2 = readJson(filepath2);

    Set<String> keys = new TreeSet<>();
    keys.addAll(data1.keySet());
    keys.addAll(data2.keySet());

    StringBuilder result = new StringBuilder("{\n");

    for (String key : keys) {
      boolean inFirst = data1.containsKey(key);
      boolean inSecond = data2.containsKey(key);

      if (inFirst && inSecond) {
        Object value1 = data1.get(key);
        Object value2 = data2.get(key);

        if (Objects.equals(value1, value2)) {
          result.append("    ").append(key).append(": ").append(value1).append("\n");
        } else {
          result.append("  - ").append(key).append(": ").append(value1).append("\n");
          result.append("  + ").append(key).append(": ").append(value2).append("\n");
        }
      } else if (inFirst) {
        result.append("  - ").append(key).append(": ").append(data1.get(key)).append("\n");
      } else {
        result.append("  + ").append(key).append(": ").append(data2.get(key)).append("\n");
      }
    }

    result.append("}");
    return result.toString();
  }

  private static Map<String, Object> readJson(String filepath) throws IOException {
    String content = Files.readString(Path.of(filepath));
    ObjectMapper mapper = new ObjectMapper();
    return mapper.readValue(content, new TypeReference<>() {});
  }
}
