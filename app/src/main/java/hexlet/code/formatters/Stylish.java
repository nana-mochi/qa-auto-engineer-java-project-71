package hexlet.code.formatters;

import hexlet.code.DiffEntry;
import java.util.Map;

public class Stylish {

  public static String format(Map<String, DiffEntry> diff) {
    StringBuilder result = new StringBuilder("{\n");

    for (DiffEntry entry : diff.values()) {
      String key = entry.getKey();
      switch (entry.getStatus()) {
        case UNCHANGED ->
            result.append("    ").append(key).append(": ").append(entry.getOldValue()).append("\n");
        case REMOVED ->
            result.append("  - ").append(key).append(": ").append(entry.getOldValue()).append("\n");
        case ADDED ->
            result.append("  + ").append(key).append(": ").append(entry.getNewValue()).append("\n");
        case CHANGED -> {
          result.append("  - ").append(key).append(": ").append(entry.getOldValue()).append("\n");
          result.append("  + ").append(key).append(": ").append(entry.getNewValue()).append("\n");
        }
        default -> throw new IllegalStateException("Unexpected status: " + entry.getStatus());
      }
    }

    result.append("}");
    return result.toString();
  }
}
