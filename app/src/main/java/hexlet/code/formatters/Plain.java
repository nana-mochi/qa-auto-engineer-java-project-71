package hexlet.code.formatters;

import hexlet.code.DiffEntry;

import java.util.List;
import java.util.Map;
import java.util.StringJoiner;

public class Plain {

    public static String format(Map<String, DiffEntry> diff) {
        StringJoiner joiner = new StringJoiner("\n");

        for (DiffEntry entry : diff.values()) {
            String key = entry.getKey();

            switch (entry.getStatus()) {
                case UNCHANGED -> {
                    // В plain-формате неизменённые свойства не выводятся
                }
                case REMOVED -> joiner.add(
                        "Property '" + key + "' was removed"
                );
                case ADDED -> joiner.add(
                        "Property '" + key + "' was added with value: "
                                + formatValue(entry.getNewValue())
                );
                case CHANGED -> joiner.add(
                        "Property '" + key + "' was updated. From "
                                + formatValue(entry.getOldValue())
                                + " to "
                                + formatValue(entry.getNewValue())
                );
                default -> throw new IllegalStateException("Unexpected status: " + entry.getStatus());
            }
        }

        return joiner.toString();
    }

    private static String formatValue(Object value) {
        if (value == null) {
            return "null";
        }
        if (value instanceof Map<?, ?> || value instanceof List<?>) {
            return "[complex value]";
        }
        if (value instanceof String) {
            return "'" + value + "'";
        }
        return String.valueOf(value);
    }
}