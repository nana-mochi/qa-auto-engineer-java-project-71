package hexlet.code;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TreeSet;

public class Differ {

  public static String generate(String filepath1, String filepath2) throws IOException {
    return generate(filepath1, filepath2, "stylish");
  }

  public static String generate(String filepath1, String filepath2, String format) throws IOException {
    Map<String, Object> data1 = readFile(filepath1);
    Map<String, Object> data2 = readFile(filepath2);

    Map<String, DiffEntry> diff = buildDiff(data1, data2);

    return switch (format.toLowerCase()) {
      case "stylish" -> StylishFormatter.format(diff);
      default -> throw new IllegalArgumentException("Unsupported format: " + format);
    };
  }

  private static Map<String, DiffEntry> buildDiff(Map<String, Object> data1, Map<String, Object> data2) {
    Set<String> keys = new TreeSet<>();
    keys.addAll(data1.keySet());
    keys.addAll(data2.keySet());

    Map<String, DiffEntry> diff = new LinkedHashMap<>();

    for (String key : keys) {
      boolean inFirst = data1.containsKey(key);
      boolean inSecond = data2.containsKey(key);

      if (inFirst && inSecond) {
        Object value1 = data1.get(key);
        Object value2 = data2.get(key);

        if (Objects.equals(value1, value2)) {
          diff.put(key, new DiffEntry(key, DiffEntry.Status.UNCHANGED, value1, value2));
        } else {
          diff.put(key, new DiffEntry(key, DiffEntry.Status.CHANGED, value1, value2));
        }
      } else if (inFirst) {
        diff.put(key, new DiffEntry(key, DiffEntry.Status.REMOVED, data1.get(key), null));
      } else {
        diff.put(key, new DiffEntry(key, DiffEntry.Status.ADDED, null, data2.get(key)));
      }
    }

    return diff;
  }

  private static Map<String, Object> readFile(String filepath) throws IOException {
    String content = Files.readString(Path.of(filepath));
    String format = getFormat(filepath);
    return Parser.parse(content, format);
  }

  private static String getFormat(String filepath) {
    int dotIndex = filepath.lastIndexOf('.');
    if (dotIndex == -1 || dotIndex == filepath.length() - 1) {
      throw new IllegalArgumentException("Unknown file format: " + filepath);
    }
    return filepath.substring(dotIndex + 1).toLowerCase();
  }
}