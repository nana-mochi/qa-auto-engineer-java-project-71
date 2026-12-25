package hexlet.code.formatters;

import hexlet.code.DiffEntry;
import java.util.List;
import java.util.Map;
import java.util.StringJoiner;

public class Stylish {

  public static String format(Map<String, DiffEntry> diff) {
    StringBuilder result = new StringBuilder("{\n");

    for (DiffEntry entry : diff.values()) {
      String key = entry.getKey();
      switch (entry.getStatus()) {
        case UNCHANGED ->
            result
                .append("    ")
                .append(key)
                .append(": ")
                .append(formatValue(entry.getOldValue()))
                .append("\n");
        case REMOVED ->
            result
                .append("  - ")
                .append(key)
                .append(": ")
                .append(formatValue(entry.getOldValue()))
                .append("\n");
        case ADDED ->
            result
                .append("  + ")
                .append(key)
                .append(": ")
                .append(formatValue(entry.getNewValue()))
                .append("\n");
        case CHANGED -> {
          result
              .append("  - ")
              .append(key)
              .append(": ")
              .append(formatValue(entry.getOldValue()))
              .append("\n");
          result
              .append("  + ")
              .append(key)
              .append(": ")
              .append(formatValue(entry.getNewValue()))
              .append("\n");
        }
        default -> throw new IllegalStateException("Unexpected status: " + entry.getStatus());
      }
    }

    result.append("}");
    return result.toString();
  }

  private static String formatValue(Object value) {
    if (value == null) {
      return "null";
    }
    if (value instanceof Map<?, ?> map) {
      StringJoiner joiner = new StringJoiner(", ", "{", "}");
      for (Map.Entry<?, ?> entry : map.entrySet()) {
        joiner.add(entry.getKey() + ": " + formatValue(entry.getValue()));
      }
      return joiner.toString();
    }
    if (value instanceof List<?> list) {
      StringJoiner joiner = new StringJoiner(", ", "[", "]");
      for (Object item : list) {
        joiner.add(formatValue(item));
      }
      return joiner.toString();
    }
    return String.valueOf(value);
  }
}
